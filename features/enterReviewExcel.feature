Feature: Enter multiple reviews using Excel

  @ExcelReview
  Scenario: Submit reviews for multiple users from excel
    Given I come on the products page again
    And I view the details of the first product again
    When I submit all reviews from excel
    Then I should be able to see confirmation text for each review
