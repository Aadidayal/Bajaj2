package com.processor.dto;

import java.util.List;
import com.fasterxml.jackson.annotation.JsonProperty;

public class ProcessingResultResponse {

    @JsonProperty("is_success")
    private Boolean successFlag;

    @JsonProperty("user_id")
    private String userId;

    @JsonProperty("email")
    private String emailAddress;

    @JsonProperty("roll_number")
    private String collegeRollNo;

    @JsonProperty("odd_numbers")
    private List<String> oddNumbersList;

    @JsonProperty("even_numbers")
    private List<String> evenNumbersList;

    @JsonProperty("alphabets")
    private List<String> alphabetList;

    @JsonProperty("special_characters")
    private List<String> specialCharList;

    @JsonProperty("sum")
    private String totalSum;

    @JsonProperty("concat_string")
    private String concatenatedOutput;

    public ProcessingResultResponse() {
    }

    public ProcessingResultResponse(Boolean successFlag, String userId, String emailAddress,
                                   String collegeRollNo, List<String> oddNumbersList,
                                   List<String> evenNumbersList, List<String> alphabetList,
                                   List<String> specialCharList, String totalSum,
                                   String concatenatedOutput) {
        this.successFlag = successFlag;
        this.userId = userId;
        this.emailAddress = emailAddress;
        this.collegeRollNo = collegeRollNo;
        this.oddNumbersList = oddNumbersList;
        this.evenNumbersList = evenNumbersList;
        this.alphabetList = alphabetList;
        this.specialCharList = specialCharList;
        this.totalSum = totalSum;
        this.concatenatedOutput = concatenatedOutput;
    }

    public Boolean getSuccessFlag() {
        return successFlag;
    }

    public void setSuccessFlag(Boolean successFlag) {
        this.successFlag = successFlag;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getEmailAddress() {
        return emailAddress;
    }

    public void setEmailAddress(String emailAddress) {
        this.emailAddress = emailAddress;
    }

    public String getCollegeRollNo() {
        return collegeRollNo;
    }

    public void setCollegeRollNo(String collegeRollNo) {
        this.collegeRollNo = collegeRollNo;
    }

    public List<String> getOddNumbersList() {
        return oddNumbersList;
    }

    public void setOddNumbersList(List<String> oddNumbersList) {
        this.oddNumbersList = oddNumbersList;
    }

    public List<String> getEvenNumbersList() {
        return evenNumbersList;
    }

    public void setEvenNumbersList(List<String> evenNumbersList) {
        this.evenNumbersList = evenNumbersList;
    }

    public List<String> getAlphabetList() {
        return alphabetList;
    }

    public void setAlphabetList(List<String> alphabetList) {
        this.alphabetList = alphabetList;
    }

    public List<String> getSpecialCharList() {
        return specialCharList;
    }

    public void setSpecialCharList(List<String> specialCharList) {
        this.specialCharList = specialCharList;
    }

    public String getTotalSum() {
        return totalSum;
    }

    public void setTotalSum(String totalSum) {
        this.totalSum = totalSum;
    }

    public String getConcatenatedOutput() {
        return concatenatedOutput;
    }

    public void setConcatenatedOutput(String concatenatedOutput) {
        this.concatenatedOutput = concatenatedOutput;
    }
}
