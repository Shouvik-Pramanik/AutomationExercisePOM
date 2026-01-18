
Feature: To drop a review for a product
  @LoginRequired
  Scenario: To successfully drop a review for a product

    Given I come on the products page
    And I view the details of the first product
    And I enter the name as "Lungs Stomach"
    And I enter the email as "lungs.stomach@test.com"
    And I enter the review as "Didn't really like the product that much. Much room for improvement!"
    And I click on submit button
    Then I should be able to see the confirmation text