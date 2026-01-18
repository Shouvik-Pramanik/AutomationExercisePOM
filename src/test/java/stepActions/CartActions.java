package stepActions;

import org.testng.Assert;
import pageObjects.CartPage;
import utilities.BrowserHandler;

public class CartActions {
    protected CartPage cp;
    public CartActions() {
        cp = new CartPage(BrowserHandler.getDriver());
    }

    public void goToCartAction() {
        cp.goToCartPage();
    }

    public void clickProceedToCheckoutAction() {
        cp.proceedToCheckout();
    }

    public void clickPlaceOrderAction() {
        cp.clickPlaceOrderButton();
    }

    public void enterNameAction(String name) {
        cp.enterName(name);
    }

    public void enterCardNumberAction(String cardNumber) {
        cp.enterCardNumber(cardNumber);
    }

    public void enterCVVAction(String cvcNumber) {
        cp.enterCvc(cvcNumber);
    }

    public void enterMonthAction(String month) {
        cp.enterExpiryMonth(month);
    }

    public void enterYearAction(String year) {
        cp.enterExpiryYear(year);
    }

    public void clickConfirmOrderButtonAction() {
        cp.clickConfirmOrder();
    }

    public void confirmOrderMessageAction() {
        String confirmMessage = cp.getConfirmationMessage();
        Assert.assertEquals(confirmMessage, "ORDER PLACED!");
    }
}
