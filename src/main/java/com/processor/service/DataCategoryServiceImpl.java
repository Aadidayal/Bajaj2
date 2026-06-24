package com.processor.service;

import com.processor.dto.ProcessingResultResponse;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class DataCategoryServiceImpl implements DataCategoryService {

    private static final String DEFAULT_USER_ID = "aadi_dayal_2310990256";
    private static final String DEFAULT_EMAIL = "aadi0256.be23@chitkara.edu.in";
    private static final String DEFAULT_ROLL_NUMBER = "2310990256";

    @Override
    public ProcessingResultResponse processInputData(List<String> rawDataInput) {
        List<String> oddNumbersList = new ArrayList<>();
        List<String> evenNumbersList = new ArrayList<>();
        List<String> alphabetList = new ArrayList<>();
        List<String> specialCharList = new ArrayList<>();
        long numberSum = 0;
        StringBuilder alphabetBuilder = new StringBuilder();

        // Process each element in the input data
        for (String element : rawDataInput) {
            if (isNumericValue(element)) {
                // Handle numeric elements
                long numValue = Long.parseLong(element);
                numberSum += numValue;

                if (numValue % 2 == 0) {
                    evenNumbersList.add(element);
                } else {
                    oddNumbersList.add(element);
                }
            } else if (isAlphabeticOnly(element)) {
                // Handle alphabetic elements
                alphabetList.add(element.toUpperCase());
                for (char c : element.toCharArray()) {
                    alphabetBuilder.append(Character.toUpperCase(c));
                }
            } else {
                // Check for special characters or mixed content
                processCharacterByCharacter(element, alphabetList, specialCharList, alphabetBuilder);
            }
        }

        // Create concatenated string with reverse order and alternating caps
        String concatenatedString = buildAlternatingCapsString(alphabetBuilder.toString());

        ProcessingResultResponse response = new ProcessingResultResponse(
                true,
                DEFAULT_USER_ID,
                DEFAULT_EMAIL,
                DEFAULT_ROLL_NUMBER,
                oddNumbersList,
                evenNumbersList,
                alphabetList,
                specialCharList,
                String.valueOf(numberSum),
                concatenatedString
        );

        return response;
    }

    private boolean isNumericValue(String element) {
        try {
            Long.parseLong(element);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private boolean isAlphabeticOnly(String element) {
        return element.matches("[a-zA-Z]+");
    }

    private void processCharacterByCharacter(String element, List<String> alphabetList,
                                            List<String> specialCharList, StringBuilder alphabetBuilder) {
        for (char c : element.toCharArray()) {
            if (Character.isLetter(c)) {
                alphabetBuilder.append(Character.toUpperCase(c));
            } else if (!Character.isDigit(c) && !Character.isWhitespace(c)) {
                specialCharList.add(String.valueOf(c));
            }
        }
    }

    private String buildAlternatingCapsString(String allAlphabets) {
        if (allAlphabets.isEmpty()) {
            return "";
        }

        // Reverse the string
        String reversedAlphabets = new StringBuilder(allAlphabets).reverse().toString();

        // Apply alternating case: uppercase, lowercase, uppercase, ...
        StringBuilder resultBuilder = new StringBuilder();
        for (int idx = 0; idx < reversedAlphabets.length(); idx++) {
            char c = reversedAlphabets.charAt(idx);
            if (idx % 2 == 0) {
                resultBuilder.append(Character.toUpperCase(c));
            } else {
                resultBuilder.append(Character.toLowerCase(c));
            }
        }

        return resultBuilder.toString();
    }
}
