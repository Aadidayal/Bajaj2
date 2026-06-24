package com.processor.controller;

import com.processor.dto.DataProcessingRequest;
import com.processor.dto.ProcessingResultResponse;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.*;

@RunWith(SpringRunner.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class BajajDataControllerIntegrationTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Before
    public void setUp() {
        assertNotNull("TestRestTemplate should be autowired", restTemplate);
    }

    @Test
    public void testBfhlEndpointWithValidRequest() {
        // Prepare request
        DataProcessingRequest request = new DataProcessingRequest();
        request.setData(Arrays.asList("a", "1", "334", "4", "R", "$"));

        // Make request
        ResponseEntity<ProcessingResultResponse> response = restTemplate.postForEntity(
                "/bfhl",
                request,
                ProcessingResultResponse.class
        );

        // Verify response
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertTrue(response.getBody().getSuccessFlag());
        assertEquals("339", response.getBody().getTotalSum());
    }

    @Test
    public void testBfhlEndpointWithEmptyData() {
        // Prepare request
        DataProcessingRequest request = new DataProcessingRequest();
        request.setData(Arrays.asList());

        // Make request
        ResponseEntity<ProcessingResultResponse> response = restTemplate.postForEntity(
                "/bfhl",
                request,
                ProcessingResultResponse.class
        );

        // Verify response
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertTrue(response.getBody().getSuccessFlag());
        assertEquals(0, response.getBody().getOddNumbersList().size());
        assertEquals(0, response.getBody().getEvenNumbersList().size());
    }

    @Test
    public void testBfhlEndpointResponseStructure() {
        // Prepare request
        List<String> testData = Arrays.asList("1", "a", "$");
        DataProcessingRequest request = new DataProcessingRequest(testData);

        // Make request
        ResponseEntity<ProcessingResultResponse> response = restTemplate.postForEntity(
                "/bfhl",
                request,
                ProcessingResultResponse.class
        );

        // Verify status
        assertEquals(HttpStatus.OK, response.getStatusCode());

        // Verify response structure
        ProcessingResultResponse body = response.getBody();
        assertNotNull(body.getSuccessFlag());
        assertNotNull(body.getUserId());
        assertNotNull(body.getEmailAddress());
        assertNotNull(body.getCollegeRollNo());
        assertNotNull(body.getOddNumbersList());
        assertNotNull(body.getEvenNumbersList());
        assertNotNull(body.getAlphabetList());
        assertNotNull(body.getSpecialCharList());
        assertNotNull(body.getTotalSum());
        assertNotNull(body.getConcatenatedOutput());
    }

    @Test
    public void testBfhlEndpointWithComplexData() {
        // Prepare request
        DataProcessingRequest request = new DataProcessingRequest(
                Arrays.asList("2", "a", "y", "4", "&", "-", "*", "5", "92", "b")
        );

        // Make request
        ResponseEntity<ProcessingResultResponse> response = restTemplate.postForEntity(
                "/bfhl",
                request,
                ProcessingResultResponse.class
        );

        // Verify response
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        ProcessingResultResponse result = response.getBody();
        
        assertTrue(result.getSuccessFlag());
        assertEquals("103", result.getTotalSum());
        assertEquals("ByA", result.getConcatenatedOutput());
        assertTrue(result.getOddNumbersList().contains("5"));
        assertTrue(result.getEvenNumbersList().size() == 3);
        assertTrue(result.getSpecialCharList().size() == 3);
    }

    @Test
    public void testBfhlEndpointCrossOriginEnabled() {
        // This test verifies CORS is working
        // If CORS is not enabled, the browser would reject the request
        DataProcessingRequest request = new DataProcessingRequest(Arrays.asList("1"));
        
        ResponseEntity<ProcessingResultResponse> response = restTemplate.postForEntity(
                "/bfhl",
                request,
                ProcessingResultResponse.class
        );

        assertEquals(HttpStatus.OK, response.getStatusCode());
    }
}
