package com.userManagement.dto;

public class ApiResponse {
    private String message;

    public ApiResponse(String message) {
        this.message = message;
    }

//  Jackson uses it internally.
    public String getMessage() {
        return message;
    }


}
