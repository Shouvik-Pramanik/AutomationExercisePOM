package api.apiObjects;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class SearchProductsApi {

    private Response response;

    public void searchProduct(String productName) {
        response = given().baseUri("https://automationexercise.com").contentType("application/x-www-form-urlencoded").formParam("search_product", productName).when().post("/api/searchProduct");
    }

    public int getStatusCode() {
        return response.getStatusCode();
    }

    public Response getResponse() {
        return response;
    }

}
