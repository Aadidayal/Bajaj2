package com.processor.dto;

import java.util.List;

public class DataProcessingRequest {

    private List<String> data;

    public DataProcessingRequest() {
    }

    public DataProcessingRequest(List<String> data) {
        this.data = data;
    }

    public List<String> getData() {
        return data;
    }

    public void setData(List<String> data) {
        this.data = data;
    }
}
