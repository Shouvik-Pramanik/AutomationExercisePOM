package pageObjects;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class VerifyQuantityPage extends BasePage{
    public VerifyQuantityPage(WebDriver driver){
        super(driver);
    }

    @FindBy(xpath = "//a[@href='/products']")
    WebElement productPage;

    @FindBy(xpath = "//a[@href='/product_details/1']")
    WebElement viewProductButton;

    @FindBy(xpath = "//p[contains(text(),' In Stock')]")
    WebElement availabilityTag;

    @FindBy(xpath = "//input[@id='quantity']")
    WebElement inputQuantity;

    @FindBy(xpath = "//button[contains(., 'Add to cart')]")
    WebElement addToCartButton;

    @FindBy(xpath = "//a[@href='/view_cart']//u[text()='View Cart']")
    WebElement cartPage;

    @FindBy(xpath = "//button[@class='disabled']")
    WebElement cartQuantity;


    public void goToProductPage() {
        productPage.click();
    }

    public void viewProduct() {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", viewProductButton);
    }

    public boolean verifyInStock() {
        return availabilityTag.isDisplayed();
    }

    public void setInputQuantity(Integer num) {
        wait.until(ExpectedConditions.visibilityOf(inputQuantity));
        inputQuantity.click();
        int current = Integer.parseInt(inputQuantity.getAttribute("value"));

        while (current < num) {
            inputQuantity.sendKeys(Keys.ARROW_UP);
            current++;
        }


    }

    public void clickAddToCart() {
        addToCartButton.click();
    }

    public void goToCartPage() {
        wait.until(ExpectedConditions.elementToBeClickable(cartPage));
        cartPage.click();
    }

    public String getQuantity() {
        return cartQuantity.getText();
    }

}
