package com.rentify.demo.DTO;

import java.util.List;

public class LoginResponse {
    private String response;
    private String userName;
    private String token;

    private List<String> roles;
    private String currentRole;
    public LoginResponse(){

    }

    public LoginResponse(String response, String userName,String token,List<String> roles,String currentRole) {
        this.response = response;
        this.userName = userName;
        this.token=token;
        this.roles=roles;
        this.currentRole=currentRole;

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

    public List<String> getRoles() {
        return roles;
    }

    public void setRoles(List<String> roles) {
        this.roles = roles;
    }

    public String getCurrentRole() {
        return currentRole;
    }

    public void setCurrentRole(String currentRole) {
        this.currentRole = currentRole;
    }
}
