package com.processor.service;

import com.processor.dto.ProcessingResultResponse;
import java.util.List;

public interface DataCategoryService {

    ProcessingResultResponse processInputData(List<String> rawDataInput);
}
