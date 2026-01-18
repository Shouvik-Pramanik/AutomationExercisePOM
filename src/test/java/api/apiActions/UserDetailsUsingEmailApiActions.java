package api.apiActions;

import api.apiObjects.UserDetailsUsingEmailApi;
import org.testng.Assert;

public class UserDetailsUsingEmailApiActions {

    private UserDetailsUsingEmailApi usapi;

    public UserDetailsUsingEmailApiActions() {
        usapi = new UserDetailsUsingEmailApi();
    }

    public void callGetUserDetailApi(String email) {
        usapi.getDetails(email);
    }

    public void verifyStatusCode(int expectedStatus) {
        Assert.assertEquals(
                usapi.getStatusCode(),
                expectedStatus,
                "Status code mismatch"
        );
    }

    public void verifyUserDetailReturned() {
        String email = usapi.getResponse().jsonPath().getString("user.email");

        Assert.assertNotNull(email, "User email is missing in response");
    }

}

