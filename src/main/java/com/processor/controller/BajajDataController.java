package com.processor.controller;

import com.processor.dto.DataProcessingRequest;
import com.processor.dto.ProcessingResultResponse;
import com.processor.service.DataCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@CrossOrigin(origins = "*")
public class BajajDataController {

    @Autowired
    private DataCategoryService dataCategoryService;

    @GetMapping("/health")
    public ResponseEntity<?> healthCheck() {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "OK");
        response.put("message", "API is running");
        response.put("timestamp", System.currentTimeMillis());
        return ResponseEntity.ok(response);
    }

    @PostMapping("/bfhl")
    public ResponseEntity<?> handleDataProcessing(
            @RequestBody(required = false) DataProcessingRequest processingRequest) {
        
        try {
            // Validate request
            if (processingRequest == null) {
                Map<String, Object> error = new HashMap<>();
                error.put("is_success", false);
                error.put("error", "Request body is required");
                return ResponseEntity.badRequest().body(error);
            }

            if (processingRequest.getData() == null) {
                Map<String, Object> error = new HashMap<>();
                error.put("is_success", false);
                error.put("error", "Field 'data' is required in request body");
                return ResponseEntity.badRequest().body(error);
            }

            if (processingRequest.getData().isEmpty()) {
                Map<String, Object> error = new HashMap<>();
                error.put("is_success", false);
                error.put("error", "Field 'data' cannot be empty");
                return ResponseEntity.badRequest().body(error);
            }

            // Process data
            ProcessingResultResponse resultResponse = dataCategoryService
                    .processInputData(processingRequest.getData());

            return ResponseEntity.ok(resultResponse);
            
        } catch (Exception e) {
            Map<String, Object> error = new HashMap<>();
            error.put("is_success", false);
            error.put("error", "Internal server error: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }
}

