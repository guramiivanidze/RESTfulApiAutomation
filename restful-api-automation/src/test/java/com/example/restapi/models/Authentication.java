package com.example.restapi.models;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Authentication model class for user authentication requests
 * This class is used for login and registration operations
 */
public class Authentication {
    
    @JsonProperty("email")
    private String email;
    
    @JsonProperty("password")
    private String password;
    
    @JsonProperty("id")
    private Integer id;
    
    @JsonProperty("token")
    private String token;
    
    @JsonProperty("error")
    private String error;
    
    // Default constructor
    public Authentication() {}
    
    // Constructor for authentication requests
    public Authentication(String email, String password) {
        this.email = email;
        this.password = password;
    }
    
    // Constructor for email-only requests
    public Authentication(String email) {
        this.email = email;
    }
    
    // Getters and Setters
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }
    
    public Integer getId() {
        return id;
    }
    
    public void setId(Integer id) {
        this.id = id;
    }
    
    public String getToken() {
        return token;
    }
    
    public void setToken(String token) {
        this.token = token;
    }
    
    public String getError() {
        return error;
    }
    
    public void setError(String error) {
        this.error = error;
    }
    
    @Override
    public String toString() {
        return "Authentication{" +
                "email='" + email + '\'' +
                ", password='" + (password != null ? "***" : "null") + '\'' +
                ", id=" + id +
                ", token='" + (token != null ? "***" : "null") + '\'' +
                ", error='" + error + '\'' +
                '}';
    }
}
