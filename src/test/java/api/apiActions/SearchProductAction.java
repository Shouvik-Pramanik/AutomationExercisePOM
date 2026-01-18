package api.apiActions;

import api.apiObjects.SearchProductsApi;
import org.testng.Assert;

import java.util.List;

public class SearchProductAction {

    SearchProductsApi spapi;

    public SearchProductAction() {
        spapi = new SearchProductsApi();
    }

    public void sendPostRequest(String productName) {
        spapi.searchProduct(productName);
    }

    public void verifyStatusCode(int expectedCode) {
        Assert.assertEquals(spapi.getStatusCode(), expectedCode, "Status mismatched");
    }

    public void verifySearchProductsReturned() {
        List<?> products = spapi.getResponse().jsonPath().getList("products");
        Assert.assertTrue(products.size()>0, "No products found");
    }
}
