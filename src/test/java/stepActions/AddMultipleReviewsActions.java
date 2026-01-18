package stepActions;

import org.testng.Assert;
import pageObjects.AddReviewPage;
import utilities.BrowserHandler;

public class AddMultipleReviewsActions {
    AddReviewPage addReviewPage;

    public AddMultipleReviewsActions() {
        addReviewPage = new AddReviewPage(BrowserHandler.getDriver());
    }

    public void submitReviewAndValidate(String name, String email, String review) throws InterruptedException {
        addReviewPage.enterName(name);
        addReviewPage.enterEmail(email);
        addReviewPage.enterReview(review);
        addReviewPage.enterSubmit();

        Assert.assertTrue(
                addReviewPage.isConfirmationTextVisible(),
                "Confirmation text not visible for review by: " + name
        );
        BrowserHandler.getDriver().navigate().refresh();
    }
}
