package stepDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import stepActions.ProductCategoryActions;

public class ProductCategorySteps {
    ProductCategoryActions pca;

    public ProductCategorySteps() {
        pca = new ProductCategoryActions();
    }

    @Given("I go to the product page")
    public void goToProductPage() {
        pca.goToProductPage();
    }

    @When("I click on the women section")
    public void clickWomenFilter() {
        pca.filterWomenAction();
    }

    @And("I click saree option on that")
    public void selectSareeOption() {
        pca.selecSareeAction();
    }

    @Then("I should see the message {string}")
    public void verifyText(String expectedText) {
        pca.verifyTextMsg(expectedText);
    }
}
