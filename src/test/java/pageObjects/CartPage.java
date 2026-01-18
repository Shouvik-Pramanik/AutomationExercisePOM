package pageObjects;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CartPage extends BasePage{
    public CartPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//a[@href='/view_cart']")
    WebElement cartButton;

    @FindBy(xpath = "//a[@class='btn btn-default check_out']")
    WebElement proceedToCheckoutButton;

    @FindBy(xpath = "//a[@href='/payment']")
    WebElement placeOrderButton;

    @FindBy(xpath = "//input[@data-qa='name-on-card']")
    WebElement nameOnCard;

    @FindBy(xpath = "//input[@data-qa='card-number']")
    WebElement cardNumber;

    @FindBy(xpath = "//input[@data-qa='cvc']")
    WebElement cvc;

    @FindBy(xpath = "//input[@data-qa='expiry-month']")
    WebElement expiryMonth;

    @FindBy(xpath = "//input[@data-qa='expiry-year']")
    WebElement expiryYear;

    @FindBy(xpath = "//button[@data-qa='pay-button']")
    WebElement confirmOrderButton;

    @FindBy(xpath = "//h2[@data-qa='order-placed']/b")
    WebElement confirmOrderMessage;

    public void goToCartPage() {
        cartButton.click();
    }

    public void proceedToCheckout() {
        proceedToCheckoutButton.click();
    }

    public void clickPlaceOrderButton() {
        wait.until(ExpectedConditions.elementToBeClickable(placeOrderButton));
        placeOrderButton.click();
    }

    public void enterName(String name) {
        wait.until(ExpectedConditions.visibilityOf(nameOnCard));
        nameOnCard.sendKeys(name);
    }

    public void enterCardNumber(String number) {
        cardNumber.sendKeys(number);
    }

    public void enterCvc(String cvcNumber) {
        cvc.sendKeys(cvcNumber);
    }

    public void enterExpiryMonth(String month) {
        expiryMonth.sendKeys(month);
    }

    public void enterExpiryYear(String year) {

        expiryYear.sendKeys(year);
    }

    public void clickConfirmOrder() {
        wait.until(ExpectedConditions.elementToBeClickable(confirmOrderButton));
        confirmOrderButton.click();
    }

    public String getConfirmationMessage() {
        return confirmOrderMessage.getText();
    }
}
