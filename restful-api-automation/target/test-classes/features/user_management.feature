@UserManagement
Feature: User Management API Testing
  As a QA Engineer
  I want to test the RESTful API endpoints for user management
  So that I can ensure the API works correctly for CRUD operations

  Background:
    Given the API base URL is "https://reqres.in/api"

  @CreateUser @Positive
  Scenario: Create a new user successfully
    Given I have user data with name "John Doe" and job "Software Engineer"
    When I send a POST request to "/users"
    Then the response status code should be 201
    And the response should contain the user name "John Doe"
    And the response should contain the user job "Software Engineer"
    And the response should contain a user id
    And the response should contain a creation timestamp

  @CreateUser @Negative
  Scenario: Create a user with missing required fields
    Given I have incomplete user data with only name "Jane Doe"
    When I send a POST request to "/users"
    Then the response status code should be 201
    And the response should contain the user name "Jane Doe"

  @ReadUser @Positive
  Scenario: Get a single user successfully
    Given a user with id 2 exists
    When I send a GET request to "/users/2"
    Then the response status code should be 200
    And the response should contain user details
    And the response should contain user id 2
    And the response should contain user email
    And the response should contain user avatar

  @ReadUser @Negative
  Scenario: Get a non-existent user
    Given a user with id 999 does not exist
    When I send a GET request to "/users/999"
    Then the response status code should be 404

  @ReadUsers @Positive
  Scenario: Get list of users successfully
    When I send a GET request to "/users"
    Then the response status code should be 200
    And the response should contain a list of users
    And the response should contain pagination information
    And each user should have required fields

  @ReadUsers @Positive
  Scenario: Get users with pagination
    When I send a GET request to "/users" with page parameter 2
    Then the response status code should be 200
    And the response should contain page number 2
    And the response should contain users for that page

  @UpdateUser @Positive
  Scenario: Update a user successfully with PUT
    Given I have updated user data with name "John Updated" and job "Senior Engineer"
    When I send a PUT request to "/users/2"
    Then the response status code should be 200
    And the response should contain the updated name "John Updated"
    And the response should contain the updated job "Senior Engineer"
    And the response should contain an update timestamp

    @Positive @UpdateUser
  Scenario: Update user details
    Given I have a user with first name "Jane" and last name "Smith"
    When I update the user with first name "Janet" and last name "Smith-Johnson"
    Then the response status code should be 200
    And the response should contain the updated first name "Janet"
    And the response should contain the updated last name "Smith-Johnson"

  @DeleteUser @Positive
  Scenario: Delete a user successfully
    Given a user with id 2 exists
    When I send a DELETE request to "/users/2"
    Then the response status code should be 204
    And the response body should be empty

  @Authentication @Positive
  Scenario: User registration successful
    Given I have registration data with email "eve.holt@reqres.in" and password "pistol"
    When I send a POST request to "/register"
    Then the response status code should be 200
    And the response should contain a user id
    And the response should contain a token

  @Authentication @Negative
  Scenario: User registration with missing password
    Given I have registration data with only email "sydney@fife"
    When I send a POST request to "/register"
    Then the response status code should be 400
    And the response should contain an error message

  @Authentication @Positive
  Scenario: User login successful
    Given I have login credentials with email "eve.holt@reqres.in" and password "cityslicka"
    When I send a POST request to "/login"
    Then the response status code should be 200
    And the response should contain a token

  @Authentication @Negative
  Scenario: User login with missing password
    Given I have login credentials with only email "peter@klaven"
    When I send a POST request to "/login"
    Then the response status code should be 400
    And the response should contain an error message
