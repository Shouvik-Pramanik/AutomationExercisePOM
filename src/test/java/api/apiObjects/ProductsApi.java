package api.apiObjects;
import io.restassured.response.Response;


import static io.restassured.RestAssured.*;
public class ProductsApi {
    private Response response;
    public void getAllProducts() {
        response = given().baseUri("https://automationexercise.com").when().get("/api/productsList");
    }

    public int getStatusCode() {
        return response.getStatusCode();
    }

    public Response getResponse() {
        return response;
    }
}
