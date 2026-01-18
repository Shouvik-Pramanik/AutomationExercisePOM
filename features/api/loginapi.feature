Feature: to send a post request using correct login credentials

  Scenario: To check response to login using correct credentials
    Given the login API is available
    When I send login request using correct email and password
    Then the response status code for login should be 200
    And the response message should be "User exists!"