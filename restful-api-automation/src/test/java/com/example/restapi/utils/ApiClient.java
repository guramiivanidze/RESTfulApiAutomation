package com.example.restapi.utils;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

/**
 * API Client utility class for handling REST API requests
 * This class provides common functionality for making HTTP requests using RestAssured
 */
public class ApiClient {
    
    private static String baseUrl;
    
    /**
     * Initialize the API client with base URL
     * @param url The base URL for the API
     */
    public static void initialize(String url) {
        baseUrl = url;
        RestAssured.baseURI = url;
    }
    
    /**
     * Get the base URL
     * @return The base URL
     */
    public static String getBaseUrl() {
        return baseUrl;
    }
    
    /**
     * Create a new request specification with default settings
     * @return RequestSpecification object
     */
    public static RequestSpecification given() {
        return RestAssured.given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .header("x-api-key", "reqres-free-v1");
    }
    
    /**
     * Send GET request to specified endpoint
     * @param endpoint The API endpoint
     * @return Response object
     */
    public static Response get(String endpoint) {
        return given().get(endpoint);
    }
    
    /**
     * Send GET request with query parameter
     * @param endpoint The API endpoint
     * @param paramName Parameter name
     * @param paramValue Parameter value
     * @return Response object
     */
    public static Response get(String endpoint, String paramName, Object paramValue) {
        return given()
                .queryParam(paramName, paramValue)
                .get(endpoint);
    }
    
    /**
     * Send POST request with body
     * @param endpoint The API endpoint
     * @param body Request body object
     * @return Response object
     */
    public static Response post(String endpoint, Object body) {
        return given()
                .body(body)
                .post(endpoint);
    }
    
    /**
     * Send PUT request with body
     * @param endpoint The API endpoint
     * @param body Request body object
     * @return Response object
     */
    public static Response put(String endpoint, Object body) {
        return given()
                .body(body)
                .put(endpoint);
    }
    
    /**
     * Send PATCH request with body
     * @param endpoint The API endpoint
     * @param body Request body object
     * @return Response object
     */
    public static Response patch(String endpoint, Object body) {
        return given()
                .body(body)
                .patch(endpoint);
    }
    
    /**
     * Send DELETE request
     * @param endpoint The API endpoint
     * @return Response object
     */
    public static Response delete(String endpoint) {
        return given().delete(endpoint);
    }
    
    /**
     * Enable request and response logging for debugging
     */
    public static void enableLogging() {
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
    }
    
    /**
     * Reset RestAssured settings
     */
    public static void reset() {
        RestAssured.reset();
    }
}
