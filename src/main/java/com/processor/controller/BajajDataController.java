package com.processor.controller;

import com.processor.dto.DataProcessingRequest;
import com.processor.dto.ProcessingResultResponse;
import com.processor.service.DataCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*")
public class BajajDataController {

    @Autowired
    private DataCategoryService dataCategoryService;

    @GetMapping("/health")
    public ResponseEntity<?> healthCheck() {
        return ResponseEntity.ok(java.util.Collections.singletonMap("status", "API is running"));
    }

    @PostMapping("/bfhl")
    public ResponseEntity<ProcessingResultResponse> handleDataProcessing(
            @RequestBody DataProcessingRequest processingRequest) {
        
        try {
            if (processingRequest == null || processingRequest.getData() == null) {
                return ResponseEntity.badRequest().build();
            }

            ProcessingResultResponse resultResponse = dataCategoryService
                    .processInputData(processingRequest.getData());

            return ResponseEntity.ok(resultResponse);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}
