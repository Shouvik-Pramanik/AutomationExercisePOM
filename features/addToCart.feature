
Feature: To add products to cart successfully
  @LoginRequired
  Scenario: To add a product to the cart successfully
    Given I land on the home page and go to the products page
    And I click add the first product to the cart
    And I click on view cart
    Then The item should be displayed in the cart
