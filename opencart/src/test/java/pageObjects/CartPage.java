package pageObjects;

import java.util.List;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;

public class CartPage extends BasePage {

    public CartPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(css = "input[name*='quantity']")
    List<WebElement> quantityFields;

    @FindBy(css = "button[data-original-title='Update']")
    WebElement updateButton;

    @FindBy(css = "button[data-original-title='Remove']")
    WebElement removeButton;

    @FindBy(css = "#content p")
    WebElement emptyCartMessage;

    @FindBy(linkText = "Checkout")
    WebElement checkoutButton;

    public void updateQuantity(String qty) {
        WebElement qtyField = quantityFields.get(0);
        qtyField.clear();
        qtyField.sendKeys(qty);
    }

    public void clickUpdate() {
        updateButton.click();
    }

    public void clickRemove() {
        removeButton.click();
    }

    public boolean isCartEmpty() {
        return emptyCartMessage.isDisplayed();
    }

    public void clickCheckout() {
        checkoutButton.click();
    }
}