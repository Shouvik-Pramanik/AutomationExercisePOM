package api.stepDefinitions;

import api.apiActions.ProductsApiActions;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ProductsApiSteps {
    ProductsApiActions actions = new ProductsApiActions();

    @Given("the get products API is available")
    public void apiAvailable() {

    }

    @When("I send GET request to products list API")
    public void sendGetRequest() {
        actions.callGetProductsApi();
    }

    @Then("the response status code should be {int}")
    public void verifyStatusCode(int statusCode) {
        actions.verifyStatusCode(statusCode);
    }

    @Then("the products list should be returned")
    public void verifyProductsList() {
        actions.verifyProductsListReturned();
    }
}
