package com.example.restapi.stepdefinitions;

import com.example.restapi.models.Resource;
import com.example.restapi.utils.ApiClient;
import com.example.restapi.utils.ResponseValidator;
import io.cucumber.java.en.*;
import io.restassured.response.Response;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Step definitions for Resource Management API testing
 * This class contains resource-specific step implementations
 */
public class ResourceStepDefinitions {
    
    private CommonStepDefinitions commonSteps = new CommonStepDefinitions();
    
    @Given("I have resource data with name {string} and color {string}")
    public void iHaveResourceDataWithNameAndColor(String name, String color) {
        Resource resource = new Resource(name, color);
        commonSteps.setCurrentResource(resource);
    }
    
    @Given("I have updated resource data with name {string} and color {string}")
    public void iHaveUpdatedResourceDataWithNameAndColor(String name, String color) {
        Resource resource = new Resource(name, color);
        commonSteps.setCurrentResource(resource);
    }
    
    @Given("I have partial resource data with color {string}")
    public void iHavePartialResourceDataWithColor(String color) {
        Resource resource = new Resource();
        resource.setColor(color);
        commonSteps.setCurrentResource(resource);
    }
    
    @Given("a resource with id {int} exists")
    public void aResourceWithIdExists(int resourceId) {
        // This is a given assumption for the test
        // In a real scenario, you might want to verify this by making a GET request
    }
    
    @Given("a resource with id {int} does not exist")
    public void aResourceWithIdDoesNotExist(int resourceId) {
        // This is a given assumption for the test
        // The API should return 404 for non-existent resources
    }
    
    @Then("the response should contain resource details")
    public void theResponseShouldContainResourceDetails() {
        Response response = commonSteps.getResponse();
        ResponseValidator.validateFieldExists(response, "data");
        ResponseValidator.validateFieldExists(response, "data.id");
        ResponseValidator.validateFieldExists(response, "data.name");
        ResponseValidator.validateFieldExists(response, "data.year");
        ResponseValidator.validateFieldExists(response, "data.color");
        ResponseValidator.validateFieldExists(response, "data.pantone_value");
    }
    
    @Then("the response should contain resource id {int}")
    public void theResponseShouldContainResourceId(int expectedId) {
        ResponseValidator.validateFieldValue(commonSteps.getResponse(), "data.id", expectedId);
    }
    
    @Then("the response should contain resource name")
    public void theResponseShouldContainResourceName() {
        Response response = commonSteps.getResponse();
        ResponseValidator.validateFieldExists(response, "data.name");
        ResponseValidator.validateFieldNotEmpty(response, "data.name");
    }
    
    @Then("the response should contain resource color")
    public void theResponseShouldContainResourceColor() {
        Response response = commonSteps.getResponse();
        ResponseValidator.validateFieldExists(response, "data.color");
        ResponseValidator.validateFieldNotEmpty(response, "data.color");
    }
    
    @Then("the response should contain resource pantone value")
    public void theResponseShouldContainResourcePantoneValue() {
        Response response = commonSteps.getResponse();
        ResponseValidator.validateFieldExists(response, "data.pantone_value");
        ResponseValidator.validateFieldNotEmpty(response, "data.pantone_value");
    }
    
    @Then("the response should contain a list of resources")
    public void theResponseShouldContainAListOfResources() {
        Response response = commonSteps.getResponse();
        ResponseValidator.validateArrayExists(response, "data");
        ResponseValidator.validateArrayNotEmpty(response, "data");
    }
    
    @Then("each resource should have required fields")
    public void eachResourceShouldHaveRequiredFields() {
        Response response = commonSteps.getResponse();
        java.util.List<java.util.Map<String, Object>> resources = response.jsonPath().getList("data");
        assertNotNull(resources, "Resources list should not be null");
        
        for (int i = 0; i < resources.size(); i++) {
            String basePath = "data[" + i + "]";
            ResponseValidator.validateFieldExists(response, basePath + ".id");
            ResponseValidator.validateFieldExists(response, basePath + ".name");
            ResponseValidator.validateFieldExists(response, basePath + ".year");
            ResponseValidator.validateFieldExists(response, basePath + ".color");
            ResponseValidator.validateFieldExists(response, basePath + ".pantone_value");
        }
    }
    
    @Then("the response should contain resources for that page")
    public void theResponseShouldContainResourcesForThatPage() {
        Response response = commonSteps.getResponse();
        ResponseValidator.validateArrayExists(response, "data");
        // Verify that we have resources (the exact number depends on the API's pagination logic)
    }
    
    @Then("the response should contain the resource name {string}")
    public void theResponseShouldContainTheResourceName(String expectedName) {
        ResponseValidator.validateFieldValue(commonSteps.getResponse(), "name", expectedName);
    }
    
    @Then("the response should contain the resource color {string}")
    public void theResponseShouldContainTheResourceColor(String expectedColor) {
        ResponseValidator.validateFieldValue(commonSteps.getResponse(), "color", expectedColor);
    }
    
    @Then("the response should contain the updated resource name {string}")
    public void theResponseShouldContainTheUpdatedResourceName(String expectedName) {
        ResponseValidator.validateFieldValue(commonSteps.getResponse(), "name", expectedName);
    }
    
    @Then("the response should contain the updated resource color {string}")
    public void theResponseShouldContainTheUpdatedResourceColor(String expectedColor) {
        ResponseValidator.validateFieldValue(commonSteps.getResponse(), "color", expectedColor);
    }
    
    @Then("the response should contain a resource id")
    public void theResponseShouldContainAResourceId() {
        Response response = commonSteps.getResponse();
        ResponseValidator.validateFieldExists(response, "id");
        ResponseValidator.validateFieldNotEmpty(response, "id");
    }

    @Given("I have a resource with name {string} and color {string}")
    public void iHaveAResourceWithNameAndColor(String name, String color) {
        Resource resource = new Resource();
        resource.setName(name);
        resource.setColor(color);
        resource.setYear(2024);
        resource.setPantoneValue("Test-" + System.currentTimeMillis());
        commonSteps.setCurrentResource(resource);
    }

    @When("I update the resource with name {string} and color {string}")
    public void iUpdateTheResourceWithNameAndColor(String name, String color) {
        Resource updateResource = new Resource();
        updateResource.setName(name);
        updateResource.setColor(color);
        updateResource.setYear(2024);
        updateResource.setPantoneValue("Test-" + System.currentTimeMillis());
        
        commonSteps.setCurrentResource(updateResource);
        Response response = ApiClient.put("/unknown/2", updateResource);
        commonSteps.setResponse(response);
    }
}
