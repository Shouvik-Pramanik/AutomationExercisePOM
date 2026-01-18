Feature: To check if product category is displayed properly or not

  Scenario: To verify if product is displayed properly
    Given I go to the product page
    When I click on the women section
    And I click saree option on that
    Then I should see the message "WOMEN - SAREE PRODUCTS"