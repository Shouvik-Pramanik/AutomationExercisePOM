package stepDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import stepActions.VerifyQuantityActions;

public class VerifyQuantitySteps {

    VerifyQuantityActions vqa;

    public VerifyQuantitySteps() {
        vqa = new VerifyQuantityActions();
    }

    @Given("I go to the product page for quantity")
    public void goToProductsPage() {
        vqa.goToProductsPageAction();
    }

    @And("I go to view product for the first product")
    public void viewProduct() {
        vqa.goToViewProductAction();
    }

    @Then("The product should be in stock")
    public void verifyInStock() {
        vqa.verifyAvailability();
    }

    @And("I clear the quantity there and input {int} as quantity")
    public void setQuantity(Integer quantity) {
        vqa.setQuantityAction(quantity);
    }

    @And("I click add to cart")
    public void addToCart() {
        vqa.addToCartAction();
    }

    @And("I go to the cart")
    public void goToCart() {
        vqa.goToCartPage();
    }

    @Then("The quantity of the product should be {string} there")
    public void verifyQuantity(String expectedQuant) {
        vqa.verifyQuantity(expectedQuant);
    }
}
