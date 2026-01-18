package api.apiObjects;

import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class VerifyLoginApi {
    private Response response;

    public void verifyLogin(String email, String password) {
        response = given().baseUri("https://automationexercise.com").contentType("application/x-www-form-urlencoded").formParam("email", email).formParam("password", password).when().post("/api/verifyLogin");
    }

    public int getStatusCode() {
        return response.getStatusCode();
    }

    public Response getResponse() {
        return response;
    }
}
