package stepDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import stepActions.ProductsActions;

public class ProductsSteps {
    ProductsActions pa;

    public ProductsSteps() {
        pa = new ProductsActions();
    }

    @Given("I land on the home page and go to the products page")
    public void goToProductsPage() {
        pa.goToProductsPageAction();
    }

    @And("I click add the first product to the cart")
    public void clickAddToCart() {
        pa.addToCartFirstProductAction();
    }

    @And("I click on view cart")
    public void clickViewCart() {
        pa.clickViewCartAction();
    }

    @Then("The item should be displayed in the cart")
    public void checkProductVisible() {
        pa.checkProductVisibleAction();
    }
}
