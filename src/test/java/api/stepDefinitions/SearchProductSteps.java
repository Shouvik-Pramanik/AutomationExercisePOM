package api.stepDefinitions;

import api.apiActions.SearchProductAction;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class SearchProductSteps {
    SearchProductAction actions = new SearchProductAction();

    @Given("the search product API is available")
    public void apiAvailable() {

    }

    @When("I search for product {string}")
    public void sendPostRequest(String productName) {
        actions.sendPostRequest(productName);
    }

    @Then("the response status code for this should be {int}")
    public void verifyResponseCode(int expectedCode) {
        actions.verifyStatusCode(expectedCode);
    }

    @And("the searched products should be returned")
    public void viewSearchedProducts() {
        actions.verifySearchProductsReturned();
    }
}
