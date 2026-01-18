Feature: I checkout and make the payment page and confirm order
  @LoginRequired
  Scenario: To successfully checkout and place order

    Given I login and go to the cart page
    And I click on proceed to check out button
    And I click on place order button
    And I enter name on card as "Lungs Stomach"
    And I enter card number as "1234 5678 9012 3456"
    And I enter cvv as "321"
    And I enter expiry month as "11"
    And I enter expiry year as "2030"
    And I click on pay and confirm order
    Then I should see the order placed confirmation
