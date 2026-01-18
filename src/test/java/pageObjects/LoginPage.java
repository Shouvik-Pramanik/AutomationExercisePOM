package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage{

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//a[@href='/login']")
    WebElement loginButton;

    @FindBy(xpath = "//input[@data-qa='login-email']")
    WebElement loginEmail;

    @FindBy(xpath = "//input[@data-qa='login-password']")
    WebElement loginPassword;

    @FindBy(xpath = "//button[@data-qa='login-button']")
    WebElement submitLoginButton;

    @FindBy(xpath = "//a[contains(., 'Logged in as')]")
    WebElement verifyLogin;

    public void goToLogin() {
        loginButton.click();
    }

    public void enterEmail(String email) {
        loginEmail.sendKeys(email);
    }

    public void enterPassword(String pass) {
        loginPassword.sendKeys(pass);
    }

    public void clickLogin() {
        submitLoginButton.click();
    }

    public boolean afterLogin() {
        return verifyLogin.isDisplayed();
    }
}
