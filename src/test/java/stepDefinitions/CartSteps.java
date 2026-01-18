package stepDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import stepActions.CartActions;

public class CartSteps {
    protected CartActions ca;
    public CartSteps() {
        ca = new CartActions();
    }

    @Given("I login and go to the cart page")
    public void goToCart() {
        ca.goToCartAction();
    }

    @And("I click on proceed to check out button")
    public void clickProceed() {
        ca.clickProceedToCheckoutAction();
    }

    @And("I click on place order button")
    public void clickPlaceOrder() {
        ca.clickPlaceOrderAction();
    }

    @And("I enter name on card as {string}")
    public void enterName(String string) {
        ca.enterNameAction(string);
    }

    @And("I enter card number as {string}")
    public void enterCardNumber(String string) {
        ca.enterCardNumberAction(string);
    }

    @And("I enter cvv as {string}")
    public void enterCvc(String string) {
        ca.enterCVVAction(string);
    }

    @And("I enter expiry month as {string}")
    public void enterMonth(String string) {
        ca.enterMonthAction(string);
    }

    @And("I enter expiry year as {string}")
    public void enterYear(String string) {
        ca.enterYearAction(string);
    }

    @And("I click on pay and confirm order")
    public void clickConfirmOrder() {
        ca.clickConfirmOrderButtonAction();
    }

    @Then("I should see the order placed confirmation")
    public void confirmOrderMessageDisplayed() {
        ca.confirmOrderMessageAction();
    }
}
