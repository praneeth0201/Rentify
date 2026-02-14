package com.rentify.demo.DTO;

public class LoginResponse {
    private String response;
    private String userName;

    public LoginResponse(){

    }

    public LoginResponse(String response, String userName) {
        this.response = response;
        this.userName = userName;
    }

    public String getResponse() {
        return response;
    }

    public void setResponse(String response) {
        this.response = response;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }
}
