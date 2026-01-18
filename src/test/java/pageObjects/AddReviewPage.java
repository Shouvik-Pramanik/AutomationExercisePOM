package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class AddReviewPage extends BasePage{
    public AddReviewPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//a[@href='/products']")
    WebElement productsButton;

    @FindBy(xpath = "//a[@href='/product_details/1']")
    WebElement viewProductButton;

    @FindBy(xpath = "//input[@id='name']")
    WebElement reviewerName;

    @FindBy(xpath = "//input[@id='email']")
    WebElement reviewerEmail;

    @FindBy(xpath = "//textarea[@id='review']")
    WebElement review;

    @FindBy(xpath = "//button[@id='button-review']")
    WebElement submitReview;

    @FindBy(xpath = "//div[@class='alert-success alert']/span")
    WebElement confirmationText;

    public void goToProductsPage() {
        productsButton.click();
    }

    public void viewProductDetails() {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", viewProductButton);
    }

    public void enterName(String name) throws InterruptedException {
        wait.until(ExpectedConditions.visibilityOf(reviewerName));
        reviewerName.sendKeys(name);
    }

    public void enterEmail(String email) throws InterruptedException {
        wait.until(ExpectedConditions.visibilityOf(reviewerEmail));
        reviewerEmail.sendKeys(email);
    }

    public void enterReview(String reviewText) throws InterruptedException {
        wait.until(ExpectedConditions.visibilityOf(review));
        review.sendKeys(reviewText);
    }

    public void enterSubmit() throws InterruptedException {
        wait.until(ExpectedConditions.elementToBeClickable(submitReview));
        submitReview.click();
    }

    public boolean isConfirmationTextVisible() {
        return confirmationText.isDisplayed();
    }
}
