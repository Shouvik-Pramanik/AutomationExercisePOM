package stepDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import stepActions.AddMultipleReviewsActions;
import stepActions.AddReviewActions;
import utilities.excelUtils;
import java.util.List;


public class AddMultipleReviewSteps {
    AddMultipleReviewsActions amra;
    AddReviewActions ara;


    public AddMultipleReviewSteps() {
        amra = new AddMultipleReviewsActions();
        ara = new AddReviewActions();
    }


    @Given("I come on the products page again")
    public void goToProductsPage() {
        ara.goToProductsPageActions();
    }

    @And("I view the details of the first product again")
    public void viewProductDetails() {
        ara.goToViewProductAction();
    }

    @When("I submit all reviews from excel")
    public void submitReviewsFromExcel() throws InterruptedException {

        String path = "src/test/resources/testdata/reviews.xlsx";
        List<String[]> reviewData = excelUtils.getReviewData(path, "Sheet1");

        for (String[] data : reviewData) {
            amra.submitReviewAndValidate(data[0], data[1], data[2]);
        }
    }
    @Then("I should be able to see confirmation text for each review")
    public void verifyText() {

    }

}
