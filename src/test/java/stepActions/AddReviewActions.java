package stepActions;

import org.testng.Assert;
import pageObjects.AddReviewPage;
import utilities.BrowserHandler;

public class AddReviewActions {
    protected AddReviewPage arp;
    public AddReviewActions() {
        arp = new AddReviewPage(BrowserHandler.getDriver());
    }

    public void goToProductsPageActions() {
        arp.goToProductsPage();
    }

    public void goToViewProductAction() {
        arp.viewProductDetails();
    }

    public void enterReviewerNameAction(String name) throws InterruptedException {
        arp.enterName(name);
    }

    public void enterReviewerEmailAction(String email) throws InterruptedException {
        arp.enterEmail(email);
    }

    public void enterReviewAction(String review) throws InterruptedException {
        arp.enterReview(review);
    }

    public void submitReviewAction() throws InterruptedException {
        arp.enterSubmit();
    }

    public void isConfirmationTextVisibleAction() {
        boolean status = arp.isConfirmationTextVisible();
        Assert.assertTrue(status);
    }
}
