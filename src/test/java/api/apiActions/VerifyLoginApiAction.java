package api.apiActions;

import api.apiObjects.VerifyLoginApi;
import org.testng.Assert;
import utilities.BrowserHandler;

import java.util.Properties;

public class VerifyLoginApiAction {
    private final VerifyLoginApi api;
    private Properties properties;

    public VerifyLoginApiAction() {
        api = new VerifyLoginApi();
    }

    public void callVerifyLoginAction() {
        String email = BrowserHandler.getProperty("email");
        String password = BrowserHandler.getProperty("password");
        api.verifyLogin(email, password);
    }

    public void verifyStatusCode(int expectedCode) {
        Assert.assertEquals(
                api.getStatusCode(),
                expectedCode,
                "Status code mismatch"
        );
    }

    public void verifyLoginSuccessMessage(String expectedMessage) {
        String actualMessage = api.getResponse().jsonPath().getString("message");

        Assert.assertEquals(actualMessage, expectedMessage, "Login Message mismatch");
    }
}
