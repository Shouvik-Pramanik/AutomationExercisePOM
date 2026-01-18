package api.apiActions;

import api.apiObjects.ProductsApi;
import org.testng.Assert;

import java.util.List;

public class ProductsApiActions {
    private ProductsApi api;

    public ProductsApiActions() {
        api = new ProductsApi();
    }

    public void callGetProductsApi() {
        api.getAllProducts();
    }

    public void verifyStatusCode(int expectedCode) {
        Assert.assertEquals(api.getStatusCode(), expectedCode, "Status Code mismatched");
    }

    public void verifyProductsListReturned() {
        List<?> products = api.getResponse().jsonPath().getList("products");

        Assert.assertTrue(products.size() > 0, "Product list is empty");
    }
}
