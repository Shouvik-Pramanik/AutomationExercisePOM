Feature: Get details of user using email

  Scenario: Validate user details obtained using email
    Given the get user details is valid
    When I send GET request to the get user details API with email as "lungs.stomach@test.com"
    Then the response status code for users details should be 200 if user is found
    And the user details should be displayed
