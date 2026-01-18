package api.apiObjects;

import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class UserDetailsUsingEmailApi {

    private Response response;

    public void getDetails(String email) {
        response = given().baseUri("https://automationexercise.com").contentType("application/x-www-form-urlencoded").queryParam("email", email).when().get("/api/getUserDetailByEmail");
    }

    public int getStatusCode() {
        return response.getStatusCode();
    }

    public Response getResponse() {
        return response;
    }
}
