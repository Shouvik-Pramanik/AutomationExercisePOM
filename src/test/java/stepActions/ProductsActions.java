package stepActions;

import org.testng.Assert;
import pageObjects.ProductsPage;
import utilities.BrowserHandler;

public class ProductsActions {
    protected ProductsPage pp;
    public ProductsActions() {
        pp = new ProductsPage(BrowserHandler.getDriver());
    }

    public void goToProductsPageAction() {
        pp.goToProductPage();
    }

    public void addToCartFirstProductAction() {
        pp.addToCartFirstProduct();
    }

    public void clickViewCartAction() {
        pp.clickViewCart();
    }

    public void checkProductVisibleAction() {
        boolean status = pp.isProductDisplayed();
        Assert.assertTrue(status);
    }
}
