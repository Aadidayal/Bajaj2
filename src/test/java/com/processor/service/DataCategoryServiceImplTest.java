package com.processor.service;

import com.processor.dto.ProcessingResultResponse;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.*;

@RunWith(SpringRunner.class)
@SpringBootTest
public class DataCategoryServiceImplTest {

    @Autowired
    private DataCategoryService dataCategoryService;

    @Before
    public void setUp() {
        assertNotNull("Service should be autowired", dataCategoryService);
    }

    @Test
    public void testExampleA() {
        // Test case Example A from requirements
        List<String> inputData = Arrays.asList("a", "1", "334", "4", "R", "$");
        ProcessingResultResponse response = dataCategoryService.processInputData(inputData);

        assertNotNull(response);
        assertTrue(response.getSuccessFlag());
        assertEquals("john_doe_17091999", response.getUserId());
        assertEquals("john@xyz.com", response.getEmailAddress());
        assertEquals("ABCD123", response.getCollegeRollNo());

        // Check odd numbers
        assertTrue(response.getOddNumbersList().contains("1"));
        assertEquals(1, response.getOddNumbersList().size());

        // Check even numbers
        assertTrue(response.getEvenNumbersList().contains("334"));
        assertTrue(response.getEvenNumbersList().contains("4"));
        assertEquals(2, response.getEvenNumbersList().size());

        // Check alphabets (uppercase)
        assertTrue(response.getAlphabetList().contains("A"));
        assertTrue(response.getAlphabetList().contains("R"));
        assertEquals(2, response.getAlphabetList().size());

        // Check special characters
        assertTrue(response.getSpecialCharList().contains("$"));
        assertEquals(1, response.getSpecialCharList().size());

        // Check sum
        assertEquals("339", response.getTotalSum());

        // Check concatenated string
        assertEquals("Ra", response.getConcatenatedOutput());
    }

    @Test
    public void testExampleB() {
        // Test case Example B from requirements
        List<String> inputData = Arrays.asList("2", "a", "y", "4", "&", "-", "*", "5", "92", "b");
        ProcessingResultResponse response = dataCategoryService.processInputData(inputData);

        assertNotNull(response);
        assertTrue(response.getSuccessFlag());

        // Check odd numbers
        assertTrue(response.getOddNumbersList().contains("5"));
        assertEquals(1, response.getOddNumbersList().size());

        // Check even numbers
        assertTrue(response.getEvenNumbersList().contains("2"));
        assertTrue(response.getEvenNumbersList().contains("4"));
        assertTrue(response.getEvenNumbersList().contains("92"));
        assertEquals(3, response.getEvenNumbersList().size());

        // Check alphabets
        assertTrue(response.getAlphabetList().contains("A"));
        assertTrue(response.getAlphabetList().contains("Y"));
        assertTrue(response.getAlphabetList().contains("B"));
        assertEquals(3, response.getAlphabetList().size());

        // Check special characters
        assertTrue(response.getSpecialCharList().contains("&"));
        assertTrue(response.getSpecialCharList().contains("-"));
        assertTrue(response.getSpecialCharList().contains("*"));
        assertEquals(3, response.getSpecialCharList().size());

        // Check sum
        assertEquals("103", response.getTotalSum());

        // Check concatenated string
        assertEquals("ByA", response.getConcatenatedOutput());
    }

    @Test
    public void testExampleC() {
        // Test case Example C from requirements
        List<String> inputData = Arrays.asList("A", "ABCD", "DOE");
        ProcessingResultResponse response = dataCategoryService.processInputData(inputData);

        assertNotNull(response);
        assertTrue(response.getSuccessFlag());

        // Check no odd numbers
        assertEquals(0, response.getOddNumbersList().size());

        // Check no even numbers
        assertEquals(0, response.getEvenNumbersList().size());

        // Check alphabets
        assertTrue(response.getAlphabetList().contains("A"));
        assertTrue(response.getAlphabetList().contains("ABCD"));
        assertTrue(response.getAlphabetList().contains("DOE"));
        assertEquals(3, response.getAlphabetList().size());

        // Check no special characters
        assertEquals(0, response.getSpecialCharList().size());

        // Check sum
        assertEquals("0", response.getTotalSum());

        // Check concatenated string
        assertEquals("EoDdCbAa", response.getConcatenatedOutput());
    }

    @Test
    public void testEmptyInput() {
        List<String> inputData = Arrays.asList();
        ProcessingResultResponse response = dataCategoryService.processInputData(inputData);

        assertNotNull(response);
        assertTrue(response.getSuccessFlag());
        assertEquals(0, response.getOddNumbersList().size());
        assertEquals(0, response.getEvenNumbersList().size());
        assertEquals(0, response.getAlphabetList().size());
        assertEquals(0, response.getSpecialCharList().size());
        assertEquals("0", response.getTotalSum());
        assertEquals("", response.getConcatenatedOutput());
    }

    @Test
    public void testOnlyNumbers() {
        List<String> inputData = Arrays.asList("10", "20", "15", "30");
        ProcessingResultResponse response = dataCategoryService.processInputData(inputData);

        assertNotNull(response);
        assertTrue(response.getSuccessFlag());
        assertTrue(response.getOddNumbersList().contains("15"));
        assertTrue(response.getEvenNumbersList().contains("10"));
        assertTrue(response.getEvenNumbersList().contains("20"));
        assertTrue(response.getEvenNumbersList().contains("30"));
        assertEquals("75", response.getTotalSum());
        assertEquals("", response.getConcatenatedOutput());
    }

    @Test
    public void testOnlyAlphabets() {
        List<String> inputData = Arrays.asList("x", "z", "m");
        ProcessingResultResponse response = dataCategoryService.processInputData(inputData);

        assertNotNull(response);
        assertTrue(response.getSuccessFlag());
        assertEquals(0, response.getOddNumbersList().size());
        assertEquals(0, response.getEvenNumbersList().size());
        assertTrue(response.getAlphabetList().contains("X"));
        assertTrue(response.getAlphabetList().contains("Z"));
        assertTrue(response.getAlphabetList().contains("M"));
        assertEquals("0", response.getTotalSum());
        assertEquals("MzX", response.getConcatenatedOutput());
    }

    @Test
    public void testOnlySpecialCharacters() {
        List<String> inputData = Arrays.asList("@", "#", "!");
        ProcessingResultResponse response = dataCategoryService.processInputData(inputData);

        assertNotNull(response);
        assertTrue(response.getSuccessFlag());
        assertEquals(0, response.getOddNumbersList().size());
        assertEquals(0, response.getEvenNumbersList().size());
        assertEquals(0, response.getAlphabetList().size());
        assertEquals(3, response.getSpecialCharList().size());
        assertEquals("0", response.getTotalSum());
    }

    @Test
    public void testMixedContent() {
        List<String> inputData = Arrays.asList("abc123", "xyz");
        ProcessingResultResponse response = dataCategoryService.processInputData(inputData);

        assertNotNull(response);
        assertTrue(response.getSuccessFlag());
        assertEquals("123", response.getTotalSum());
        assertTrue(response.getAlphabetList().size() > 0);
    }

    @Test
    public void testLargeNumbers() {
        List<String> inputData = Arrays.asList("1000", "2000", "999");
        ProcessingResultResponse response = dataCategoryService.processInputData(inputData);

        assertNotNull(response);
        assertTrue(response.getSuccessFlag());
        assertEquals("3999", response.getTotalSum());
    }

    @Test
    public void testResponseStructure() {
        List<String> inputData = Arrays.asList("1", "a");
        ProcessingResultResponse response = dataCategoryService.processInputData(inputData);

        assertNotNull(response);
        assertNotNull(response.getSuccessFlag());
        assertNotNull(response.getUserId());
        assertNotNull(response.getEmailAddress());
        assertNotNull(response.getCollegeRollNo());
        assertNotNull(response.getOddNumbersList());
        assertNotNull(response.getEvenNumbersList());
        assertNotNull(response.getAlphabetList());
        assertNotNull(response.getSpecialCharList());
        assertNotNull(response.getTotalSum());
        assertNotNull(response.getConcatenatedOutput());
    }
}
