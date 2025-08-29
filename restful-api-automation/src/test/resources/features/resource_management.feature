@ResourceManagement
Feature: Resource Management API Testing
  As a QA Engineer
  I want to test the RESTful API endpoints for resource management
  So that I can ensure the API works correctly for resource operations

  Background:
    Given the API base URL is "https://reqres.in/api"

  @ReadResource @Positive
  Scenario: Get a single resource successfully
    Given a resource with id 2 exists
    When I send a GET request to "/unknown/2"
    Then the response status code should be 200
    And the response should contain resource details
    And the response should contain resource id 2
    And the response should contain resource name
    And the response should contain resource color
    And the response should contain resource pantone value

  @ReadResource @Negative
  Scenario: Get a non-existent resource
    Given a resource with id 999 does not exist
    When I send a GET request to "/unknown/999"
    Then the response status code should be 404

  @ReadResources @Positive
  Scenario: Get list of resources successfully
    When I send a GET request to "/unknown"
    Then the response status code should be 200
    And the response should contain a list of resources
    And the response should contain pagination information
    And each resource should have required fields

  @ReadResources @Positive
  Scenario: Get resources with pagination
    When I send a GET request to "/unknown" with page parameter 2
    Then the response status code should be 200
    And the response should contain page number 2
    And the response should contain resources for that page

  @CreateResource @Positive
  Scenario: Create a new resource successfully
    Given I have resource data with name "Custom Color" and color "#FF5733"
    When I send a POST request to "/unknown"
    Then the response status code should be 201
    And the response should contain the resource name "Custom Color"
    And the response should contain the resource color "#FF5733"
    And the response should contain a resource id
    And the response should contain a creation timestamp

  @UpdateResource @Positive
  Scenario: Update a resource successfully with PUT
    Given I have updated resource data with name "Updated Color" and color "#33FF57"
    When I send a PUT request to "/unknown/2"
    Then the response status code should be 200
    And the response should contain the updated name "Updated Color"
    And the response should contain the updated color "#33FF57"
    And the response should contain an update timestamp

    @Positive @UpdateResource
  Scenario: Update resource details
    Given I have a resource with name "cerulean" and color "#98B2D1"
    When I update the resource with name "cerulean-updated" and color "#FF5733"
    Then the response status code should be 200
    And the response should contain the updated resource name "cerulean-updated"
    And the response should contain the updated resource color "#FF5733"

  @DeleteResource @Positive
  Scenario: Delete a resource successfully
    Given a resource with id 2 exists
    When I send a DELETE request to "/unknown/2"
    Then the response status code should be 204
    And the response body should be empty
