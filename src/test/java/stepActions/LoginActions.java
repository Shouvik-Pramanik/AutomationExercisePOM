package stepActions;

import org.testng.Assert;
import pageObjects.LoginPage;
import utilities.BrowserHandler;

import java.io.IOException;

public class LoginActions {

    protected LoginPage lp;
    protected String email;
    protected String password;

    public LoginActions() throws IOException {
        lp = new LoginPage(BrowserHandler.getDriver());
        this.email = BrowserHandler.getProperty("email");
        this.password = BrowserHandler.getProperty("password");
    }

    public void goToLoginAction() {
        lp.goToLogin();
    }

    public void inputEmailAction() {
        lp.enterEmail(email);
    }

    public void inputPasswordAction() {
        lp.enterPassword(password);
    }

    public void clickLoginAction() {
        lp.clickLogin();
    }

    public void verifyLoginAction() {
        boolean status = lp.afterLogin();
        Assert.assertTrue(status);
    }
}
