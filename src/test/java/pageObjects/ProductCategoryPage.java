package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ProductCategoryPage extends BasePage{
    public ProductCategoryPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//a[@href='/products']")
    WebElement productPageButton;

    @FindBy(xpath = "//a[@href='#Women']")
    WebElement womenCategory;

    @FindBy(xpath = "//a[text()='Saree ']")
    WebElement sareeFilter;

    @FindBy(xpath = "//h2[text()='Women - Saree Products']")
    WebElement womenTextHeader;

    public void clickProductPage() {
        productPageButton.click();
    }

    public void filterWomen() {
        womenCategory.click();
    }

    public void selectSaree() {
        wait.until(ExpectedConditions.elementToBeClickable(sareeFilter));
        sareeFilter.click();
    }

    public String getVerificationText() {
        return womenTextHeader.getText();
    }


}
