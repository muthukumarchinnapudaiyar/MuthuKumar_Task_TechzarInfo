package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ProductDetailsPage extends BasePage {

    public ProductDetailsPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(id = "button-cart")
    WebElement addToCartButton;

    @FindBy(id = "input-quantity")
    WebElement quantityField;

    public void setQuantity(String qty) {
        quantityField.clear();
        quantityField.sendKeys(qty);
    }

    public void clickAddToCart() {
        addToCartButton.click();
    }
}