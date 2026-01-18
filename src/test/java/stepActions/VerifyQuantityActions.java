package stepActions;

import org.testng.Assert;
import pageObjects.VerifyQuantityPage;
import utilities.BrowserHandler;

public class VerifyQuantityActions {

    protected VerifyQuantityPage vqp;

    public VerifyQuantityActions() {
        vqp = new VerifyQuantityPage(BrowserHandler.getDriver());
    }

    public void goToProductsPageAction() {
        vqp.goToProductPage();
    }

    public void goToViewProductAction() {
        vqp.viewProduct();
    }

    public void verifyAvailability() {
        boolean status = vqp.verifyInStock();
        Assert.assertTrue(status);
    }

    public void setQuantityAction(Integer num) {
        vqp.setInputQuantity(num);
    }

    public void addToCartAction() {
        vqp.clickAddToCart();
    }

    public void goToCartPage() {
        vqp.goToCartPage();
    }

    public void verifyQuantity(String expectedQuantity) {
        String actualQuantity = vqp.getQuantity();
        Assert.assertEquals(actualQuantity, expectedQuantity, "Quantity mismatch please recheck!");
    }
}
