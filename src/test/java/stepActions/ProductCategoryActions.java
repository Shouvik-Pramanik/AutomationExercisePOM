package stepActions;

import org.testng.Assert;
import pageObjects.ProductCategoryPage;
import utilities.BrowserHandler;

public class ProductCategoryActions {
    protected ProductCategoryPage pcp;

    public ProductCategoryActions() {
        pcp = new ProductCategoryPage(BrowserHandler.getDriver());
    }

    public void goToProductPage() {
        pcp.clickProductPage();
    }

    public void filterWomenAction() {
        pcp.filterWomen();
    }

    public void selecSareeAction() {
        pcp.selectSaree();
    }

    public void verifyTextMsg(String expectedText) {
        String actualText = pcp.getVerificationText();
        Assert.assertEquals(actualText, expectedText, "Did not match");
    }
}
