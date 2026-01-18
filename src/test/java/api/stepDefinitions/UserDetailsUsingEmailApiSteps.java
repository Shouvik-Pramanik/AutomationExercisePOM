package api.stepDefinitions;

import api.apiActions.UserDetailsUsingEmailApiActions;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class UserDetailsUsingEmailApiSteps {
    UserDetailsUsingEmailApiActions actions;

    public UserDetailsUsingEmailApiSteps() {
        actions = new UserDetailsUsingEmailApiActions();
    }

    @Given("the get user details is valid")
    public void apiIsValid() {

    }

    @When("I send GET request to the get user details API with email as {string}")
    public void sendGetRequest(String email) {
        actions.callGetUserDetailApi(email);
    }

    @Then("the response status code for users details should be {int} if user is found")
    public void verifyStatusCode(Integer expectedCode) {
        actions.verifyStatusCode(expectedCode);
    }

    @And("the user details should be displayed")
    public void viewUserDetails() {
        actions.verifyUserDetailReturned();
    }
}
