package com.example.restapi.stepdefinitions;

import com.example.restapi.models.User;
import com.example.restapi.models.Authentication;
import com.example.restapi.utils.ApiClient;
import com.example.restapi.utils.ResponseValidator;
import io.cucumber.java.en.*;
import io.restassured.response.Response;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Step definitions for User Management API testing
 * This class contains user-specific step implementations
 */
public class UserStepDefinitions {
    
    private CommonStepDefinitions commonSteps = new CommonStepDefinitions();
    
    @Given("I have user data with name {string} and job {string}")
    public void iHaveUserDataWithNameAndJob(String name, String job) {
        User user = new User(name, job);
        commonSteps.setCurrentUser(user);
    }
    
    @Given("I have incomplete user data with only name {string}")
    public void iHaveIncompleteUserDataWithOnlyName(String name) {
        User user = new User(name, null);
        commonSteps.setCurrentUser(user);
    }
    
    @Given("I have updated user data with name {string} and job {string}")
    public void iHaveUpdatedUserDataWithNameAndJob(String name, String job) {
        User user = new User(name, job);
        commonSteps.setCurrentUser(user);
    }
    
    @Given("I have partial user data with job {string}")
    public void iHavePartialUserDataWithJob(String job) {
        User user = new User();
        user.setJob(job);
        commonSteps.setCurrentUser(user);
    }
    
    @Given("a user with id {int} exists")
    public void aUserWithIdExists(int userId) {
        // This is a given assumption for the test
        // In a real scenario, you might want to verify this by making a GET request
    }
    
    @Given("a user with id {int} does not exist")
    public void aUserWithIdDoesNotExist(int userId) {
        // This is a given assumption for the test
        // The API should return 404 for non-existent users
    }
    
    @Given("I have registration data with email {string} and password {string}")
    public void iHaveRegistrationDataWithEmailAndPassword(String email, String password) {
        Authentication authData = new Authentication(email, password);
        commonSteps.setCurrentAuth(authData);
    }
    
    @Given("I have registration data with only email {string}")
    public void iHaveRegistrationDataWithOnlyEmail(String email) {
        Authentication authData = new Authentication(email);
        commonSteps.setCurrentAuth(authData);
    }
    
    @Given("I have login credentials with email {string} and password {string}")
    public void iHaveLoginCredentialsWithEmailAndPassword(String email, String password) {
        Authentication authData = new Authentication(email, password);
        commonSteps.setCurrentAuth(authData);
    }
    
    @Given("I have login credentials with only email {string}")
    public void iHaveLoginCredentialsWithOnlyEmail(String email) {
        Authentication authData = new Authentication(email);
        commonSteps.setCurrentAuth(authData);
    }
    
    @Then("the response should contain the user name {string}")
    public void theResponseShouldContainTheUserName(String expectedName) {
        ResponseValidator.validateFieldValue(commonSteps.getResponse(), "name", expectedName);
    }
    
    @Then("the response should contain the user job {string}")
    public void theResponseShouldContainTheUserJob(String expectedJob) {
        ResponseValidator.validateFieldValue(commonSteps.getResponse(), "job", expectedJob);
    }
    
    @Then("the response should contain the updated first name {string}")
    public void theResponseShouldContainTheUpdatedFirstName(String expectedFirstName) {
        ResponseValidator.validateFieldValue(commonSteps.getResponse(), "first_name", expectedFirstName);
    }
    
    @Then("the response should contain the updated last name {string}")
    public void theResponseShouldContainTheUpdatedLastName(String expectedLastName) {
        ResponseValidator.validateFieldValue(commonSteps.getResponse(), "last_name", expectedLastName);
    }
    
    @Then("the response should contain the updated job {string}")
    public void theResponseShouldContainTheUpdatedJob(String expectedJob) {
        ResponseValidator.validateFieldValue(commonSteps.getResponse(), "job", expectedJob);
    }
    
    @Then("the response should contain a user id")
    public void theResponseShouldContainAUserId() {
        ResponseValidator.validateFieldExists(commonSteps.getResponse(), "id");
        ResponseValidator.validateFieldNotEmpty(commonSteps.getResponse(), "id");
    }
    
    @Then("the response should contain user details")
    public void theResponseShouldContainUserDetails() {
        Response response = commonSteps.getResponse();
        ResponseValidator.validateFieldExists(response, "data");
        ResponseValidator.validateFieldExists(response, "data.id");
        ResponseValidator.validateFieldExists(response, "data.email");
        ResponseValidator.validateFieldExists(response, "data.first_name");
        ResponseValidator.validateFieldExists(response, "data.last_name");
    }
    
    @Then("the response should contain user id {int}")
    public void theResponseShouldContainUserId(int expectedId) {
        ResponseValidator.validateFieldValue(commonSteps.getResponse(), "data.id", expectedId);
    }
    
    @Then("the response should contain user email")
    public void theResponseShouldContainUserEmail() {
        Response response = commonSteps.getResponse();
        ResponseValidator.validateFieldExists(response, "data.email");
        ResponseValidator.validateFieldNotEmpty(response, "data.email");
    }
    
    @Then("the response should contain user avatar")
    public void theResponseShouldContainUserAvatar() {
        Response response = commonSteps.getResponse();
        ResponseValidator.validateFieldExists(response, "data.avatar");
        ResponseValidator.validateFieldNotEmpty(response, "data.avatar");
    }
    
    @Then("the response should contain a list of users")
    public void theResponseShouldContainAListOfUsers() {
        Response response = commonSteps.getResponse();
        ResponseValidator.validateArrayExists(response, "data");
        ResponseValidator.validateArrayNotEmpty(response, "data");
    }
    
    @Then("each user should have required fields")
    public void eachUserShouldHaveRequiredFields() {
        Response response = commonSteps.getResponse();
        java.util.List<java.util.Map<String, Object>> users = response.jsonPath().getList("data");
        assertNotNull(users, "Users list should not be null");
        
        for (int i = 0; i < users.size(); i++) {
            String basePath = "data[" + i + "]";
            ResponseValidator.validateFieldExists(response, basePath + ".id");
            ResponseValidator.validateFieldExists(response, basePath + ".email");
            ResponseValidator.validateFieldExists(response, basePath + ".first_name");
            ResponseValidator.validateFieldExists(response, basePath + ".last_name");
            ResponseValidator.validateFieldExists(response, basePath + ".avatar");
        }
    }
    
    @Then("the response should contain users for that page")
    public void theResponseShouldContainUsersForThatPage() {
        Response response = commonSteps.getResponse();
        ResponseValidator.validateArrayExists(response, "data");
        // Verify that we have users (the exact number depends on the API's pagination logic)
    }
    
    @Then("the response should contain a token")
    public void theResponseShouldContainAToken() {
        Response response = commonSteps.getResponse();
        ResponseValidator.validateFieldExists(response, "token");
        ResponseValidator.validateFieldNotEmpty(response, "token");
    }
    
    @Then("the response should contain an error message")
    public void theResponseShouldContainAnErrorMessage() {
        Response response = commonSteps.getResponse();
        ResponseValidator.validateFieldExists(response, "error");
        ResponseValidator.validateFieldNotEmpty(response, "error");
    }

    @Given("I have a user with first name {string} and last name {string}")
    public void iHaveAUserWithFirstNameAndLastName(String firstName, String lastName) {
        User user = new User();
        user.setFirstName(firstName);
        user.setLastName(lastName);
        user.setEmail(firstName.toLowerCase() + "." + lastName.toLowerCase() + "@reqres.in");
        commonSteps.setCurrentUser(user);
    }

    @When("I update the user with first name {string} and last name {string}")
    public void iUpdateTheUserWithFirstNameAndLastName(String firstName, String lastName) {
        User updateUser = new User();
        updateUser.setFirstName(firstName);
        updateUser.setLastName(lastName);
        updateUser.setEmail(firstName.toLowerCase() + "." + lastName.toLowerCase() + "@reqres.in");
        
        commonSteps.setCurrentUser(updateUser);
        Response response = ApiClient.put("/users/2", updateUser);
        commonSteps.setResponse(response);
    }
}
