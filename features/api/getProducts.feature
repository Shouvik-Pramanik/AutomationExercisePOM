Feature: Get all products list API

  Scenario: Validate get all products API
    Given the get products API is available
    When I send GET request to products list API
    Then the response status code should be 200
    And the products list should be returned
