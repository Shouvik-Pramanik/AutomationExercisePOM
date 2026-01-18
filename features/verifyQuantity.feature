Feature: To verify the quantity of product in cart

  Scenario: To see if the product quantity in cart is same as the quantity selected from product description page

    Given I go to the product page for quantity
    And I go to view product for the first product
    Then The product should be in stock
    And I clear the quantity there and input 4 as quantity
    And I click add to cart
    And I go to the cart
    Then The quantity of the product should be "4" there
