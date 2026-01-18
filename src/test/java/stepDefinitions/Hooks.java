package stepDefinitions;

import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeAll;
import org.openqa.selenium.WebDriver;
import stepActions.LoginActions;
import utilities.BrowserHandler;

import java.io.IOException;
import java.util.Properties;

public class Hooks {
    Properties p;
    @Before
    public void setup() throws IOException {
        WebDriver driver = BrowserHandler.getDriver();
        driver.get(BrowserHandler.getBaseUrl());
        driver.manage().window().maximize();
    }

    @Before("@LoginRequired")
    public void loginBeforeScenario() throws IOException {
        LoginActions login = new LoginActions();
        login.goToLoginAction();
        login.inputEmailAction();
        login.inputPasswordAction();
        login.clickLoginAction();
        login.verifyLoginAction();
    }

    @After
    public static void tearDown() {
        BrowserHandler.quitDriver();
    }
}
