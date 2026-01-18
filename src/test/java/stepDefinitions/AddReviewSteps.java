package stepDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import stepActions.AddReviewActions;

public class AddReviewSteps {
    protected AddReviewActions ara;

    public AddReviewSteps() {
        ara = new AddReviewActions();
    }

    @Given("I come on the products page")
    public void goToProductsPage() {
        ara.goToProductsPageActions();
    }

    @And("I view the details of the first product")
    public void viewProductDetails() {
        ara.goToViewProductAction();
    }

    @And("I enter the name as {string}")
    public void enterName(String string) throws InterruptedException {
        ara.enterReviewerNameAction(string);
    }

    @And("I enter the email as {string}")
    public void enterEmail(String string) throws InterruptedException {
        ara.enterReviewerEmailAction(string);
    }

    @And("I enter the review as {string}")
    public void enterReview(String string) throws InterruptedException {
        ara.enterReviewAction(string);
    }

    @And("I click on submit button")
    public void clickSubmit() throws InterruptedException {
        ara.submitReviewAction();
    }

    @Then("I should be able to see the confirmation text")
    public void isConfTextVisible() {
        ara.isConfirmationTextVisibleAction();
    }


}
