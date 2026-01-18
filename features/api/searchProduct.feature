Feature: Search product API

  Scenario: Search product using keyword
    Given the search product API is available
    When I search for product "tshirt"
    Then the response status code for this should be 200
    And the searched products should be returned
