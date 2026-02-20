package com.rentify.demo.DTO;

public class LoginResponse {
    private String response;
    private String userName;
    private String token;
    public LoginResponse(){

    }

    public LoginResponse(String response, String userName,String token) {
        this.response = response;
        this.userName = userName;
        this.token=token;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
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
