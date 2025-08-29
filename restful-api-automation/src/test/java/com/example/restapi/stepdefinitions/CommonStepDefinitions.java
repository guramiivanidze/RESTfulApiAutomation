package com.example.restapi.stepdefinitions;

import com.example.restapi.models.User;
import com.example.restapi.models.Resource;
import com.example.restapi.models.Authentication;
import com.example.restapi.utils.ApiClient;
import com.example.restapi.utils.ResponseValidator;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import io.restassured.response.Response;

/**
 * Shared step definitions for common API operations
 * This class contains step implementations that are used across different features
 */
public class CommonStepDefinitions {
    
    private static Response response;
    private static User currentUser;
    private static Resource currentResource;
    private static Authentication currentAuth;
    
    @Before
    public void setUp() {
        ApiClient.initialize("https://reqres.in/api");
        ApiClient.enableLogging();
    }
    
    @Given("the API base URL is {string}")
    public void theApiBaseUrlIs(String baseUrl) {
        ApiClient.initialize(baseUrl);
    }
    
    @When("I send a POST request to {string}")
    public void iSendAPostRequestTo(String endpoint) {
        if (endpoint.equals("/register") || endpoint.equals("/login")) {
            response = ApiClient.post(endpoint, currentAuth);
        } else if (endpoint.contains("/unknown")) {
            response = ApiClient.post(endpoint, currentResource);
        } else {
            response = ApiClient.post(endpoint, currentUser);
        }
    }
    
    @When("I send a GET request to {string}")
    public void iSendAGetRequestTo(String endpoint) {
        response = ApiClient.get(endpoint);
    }
    
    @When("I send a GET request to {string} with page parameter {int}")
    public void iSendAGetRequestToWithPageParameter(String endpoint, int page) {
        response = ApiClient.get(endpoint, "page", page);
    }
    
    @When("I send a PUT request to {string}")
    public void iSendAPutRequestTo(String endpoint) {
        if (endpoint.contains("/unknown")) {
            response = ApiClient.put(endpoint, currentResource);
        } else {
            response = ApiClient.put(endpoint, currentUser);
        }
    }
    
    @When("I send a PATCH request to {string}")
    public void iSendAPatchRequestTo(String endpoint) {
        if (endpoint.contains("/unknown")) {
            response = ApiClient.patch(endpoint, currentResource);
        } else {
            response = ApiClient.patch(endpoint, currentUser);
        }
    }
    
    @When("I send a DELETE request to {string}")
    public void iSendADeleteRequestTo(String endpoint) {
        response = ApiClient.delete(endpoint);
    }
    
    @Then("the response status code should be {int}")
    public void theResponseStatusCodeShouldBe(int expectedStatusCode) {
        ResponseValidator.validateStatusCode(response, expectedStatusCode);
    }
    
    @Then("the response body should be empty")
    public void theResponseBodyShouldBeEmpty() {
        ResponseValidator.validateEmptyBody(response);
    }
    
    @Then("the response should contain pagination information")
    public void theResponseShouldContainPaginationInformation() {
        ResponseValidator.validateFieldExists(response, "page");
        ResponseValidator.validateFieldExists(response, "per_page");
        ResponseValidator.validateFieldExists(response, "total");
        ResponseValidator.validateFieldExists(response, "total_pages");
    }
    
    @Then("the response should contain page number {int}")
    public void theResponseShouldContainPageNumber(int expectedPage) {
        ResponseValidator.validateFieldValue(response, "page", expectedPage);
    }
    
    @Then("the response should contain a creation timestamp")
    public void theResponseShouldContainACreationTimestamp() {
        ResponseValidator.validateFieldExists(response, "createdAt");
        ResponseValidator.validateFieldNotEmpty(response, "createdAt");
    }
    
    @Then("the response should contain an update timestamp")
    public void theResponseShouldContainAnUpdateTimestamp() {
        ResponseValidator.validateFieldExists(response, "updatedAt");
        ResponseValidator.validateFieldNotEmpty(response, "updatedAt");
    }
    
    @Then("the response should contain the updated name {string}")
    public void theResponseShouldContainTheUpdatedName(String expectedName) {
        ResponseValidator.validateFieldValue(response, "name", expectedName);
    }
    
    @Then("the response should contain the updated color {string}")
    public void theResponseShouldContainTheUpdatedColor(String expectedColor) {
        ResponseValidator.validateFieldValue(response, "color", expectedColor);
    }
    
    // Setters for sharing data between step definition classes
    public void setCurrentUser(User user) {
        currentUser = user;
    }
    
    public void setCurrentResource(Resource resource) {
        currentResource = resource;
    }
    
    public void setCurrentAuth(Authentication authData) {
        currentAuth = authData;
    }
    
    public void setResponse(Response response) {
        CommonStepDefinitions.response = response;
    }
    
    public Response getResponse() {
        return response;
    }
}
