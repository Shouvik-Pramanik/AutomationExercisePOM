package pageObjects;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ProductsPage extends BasePage{
    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//a[@href='/products']")
    WebElement productsButton;

    @FindBy(xpath = "(//a[contains(@class, 'add-to-cart')])[1]")
    WebElement firstProductAddToCart;

    @FindBy(xpath = "//a[@href='/view_cart']")
    WebElement viewCartButton;

    @FindBy(xpath = "//tr[@id='product-1']")
    WebElement firstCartProduct;


    public void goToProductPage() {
        productsButton.click();
    }

    public void addToCartFirstProduct() {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", firstProductAddToCart);
    }

    public void clickViewCart() {
        viewCartButton.click();
    }

    public boolean isProductDisplayed() {
        return firstCartProduct.isDisplayed();
    }
}
