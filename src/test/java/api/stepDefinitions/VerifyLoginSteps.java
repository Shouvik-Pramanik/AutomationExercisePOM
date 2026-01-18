package api.stepDefinitions;

import api.apiActions.VerifyLoginApiAction;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class VerifyLoginSteps {
    private VerifyLoginApiAction actions;

    public VerifyLoginSteps() {
        actions = new VerifyLoginApiAction();
    }

    @Given("the login API is available")
    public void apiAvailable() {

    }

    @When("I send login request using correct email and password")
    public void sendLoginRequest() {
        actions.callVerifyLoginAction();
    }

    @Then("the response status code for login should be {int}")
    public  void verifyStatusCode(Integer expectedCode) {
        actions.verifyStatusCode(expectedCode);
    }

    @And("the response message should be {string}")
    public void verifyResponseMessage(String message) {
        actions.verifyLoginSuccessMessage(message);
    }
}
