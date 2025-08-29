package com.example.restapi.utils;

import io.restassured.response.Response;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Response validator utility class for validating API responses
 * This class provides common validation methods for API testing
 */
public class ResponseValidator {
    
    /**
     * Validate response status code
     * @param response The API response
     * @param expectedStatusCode Expected status code
     */
    public static void validateStatusCode(Response response, int expectedStatusCode) {
        int actualStatusCode = response.getStatusCode();
        assertEquals(expectedStatusCode, actualStatusCode, 
            String.format("Expected status code %d but got %d. Response: %s", 
                expectedStatusCode, actualStatusCode, response.getBody().asString()));
    }
    
    /**
     * Validate that response contains a specific field
     * @param response The API response
     * @param fieldPath JSONPath expression for the field
     */
    public static void validateFieldExists(Response response, String fieldPath) {
        assertNotNull(response.jsonPath().get(fieldPath), 
            String.format("Field '%s' should exist in response: %s", fieldPath, response.getBody().asString()));
    }
    
    /**
     * Validate field value in response
     * @param response The API response
     * @param fieldPath JSONPath expression for the field
     * @param expectedValue Expected value
     */
    public static void validateFieldValue(Response response, String fieldPath, Object expectedValue) {
        Object actualValue = response.jsonPath().get(fieldPath);
        assertEquals(expectedValue, actualValue, 
            String.format("Field '%s' should have value '%s' but got '%s'. Response: %s", 
                fieldPath, expectedValue, actualValue, response.getBody().asString()));
    }
    
    /**
     * Validate that response body is empty
     * @param response The API response
     */
    public static void validateEmptyBody(Response response) {
        String body = response.getBody().asString();
        assertTrue(body == null || body.trim().isEmpty(), 
            String.format("Response body should be empty but got: %s", body));
    }
    
    /**
     * Validate that response contains an array
     * @param response The API response
     * @param arrayPath JSONPath expression for the array
     */
    public static void validateArrayExists(Response response, String arrayPath) {
        Object array = response.jsonPath().get(arrayPath);
        assertNotNull(array, String.format("Array '%s' should exist in response", arrayPath));
        assertTrue(array instanceof java.util.List, 
            String.format("Field '%s' should be an array", arrayPath));
    }
    
    /**
     * Validate array size
     * @param response The API response
     * @param arrayPath JSONPath expression for the array
     * @param expectedSize Expected array size
     */
    public static void validateArraySize(Response response, String arrayPath, int expectedSize) {
        java.util.List<?> array = response.jsonPath().getList(arrayPath);
        assertNotNull(array, String.format("Array '%s' should exist", arrayPath));
        assertEquals(expectedSize, array.size(), 
            String.format("Array '%s' should have size %d but got %d", arrayPath, expectedSize, array.size()));
    }
    
    /**
     * Validate that array is not empty
     * @param response The API response
     * @param arrayPath JSONPath expression for the array
     */
    public static void validateArrayNotEmpty(Response response, String arrayPath) {
        java.util.List<?> array = response.jsonPath().getList(arrayPath);
        assertNotNull(array, String.format("Array '%s' should exist", arrayPath));
        assertFalse(array.isEmpty(), String.format("Array '%s' should not be empty", arrayPath));
    }
    
    /**
     * Validate response time
     * @param response The API response
     * @param maxTimeInMs Maximum acceptable response time in milliseconds
     */
    public static void validateResponseTime(Response response, long maxTimeInMs) {
        long responseTime = response.getTime();
        assertTrue(responseTime <= maxTimeInMs, 
            String.format("Response time should be less than %d ms but got %d ms", maxTimeInMs, responseTime));
    }
    
    /**
     * Validate content type header
     * @param response The API response
     * @param expectedContentType Expected content type
     */
    public static void validateContentType(Response response, String expectedContentType) {
        String actualContentType = response.getContentType();
        assertTrue(actualContentType.contains(expectedContentType), 
            String.format("Content type should contain '%s' but got '%s'", expectedContentType, actualContentType));
    }
    
    /**
     * Validate that field is not null or empty
     * @param response The API response
     * @param fieldPath JSONPath expression for the field
     */
    public static void validateFieldNotEmpty(Response response, String fieldPath) {
        Object value = response.jsonPath().get(fieldPath);
        assertNotNull(value, String.format("Field '%s' should not be null", fieldPath));
        
        if (value instanceof String) {
            assertFalse(((String) value).trim().isEmpty(), 
                String.format("Field '%s' should not be empty", fieldPath));
        }
    }
}
