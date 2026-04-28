package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CheckoutPage extends BasePage {

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(id = "button-payment-address")
    WebElement continueBilling;

    @FindBy(id = "button-shipping-address")
    WebElement continueShipping;

    @FindBy(id = "button-payment-method")
    WebElement continuePayment;

    @FindBy(id = "button-confirm")
    WebElement confirmOrder;

    public void continueBillingAddress() {
        continueBilling.click();
    }

    public void continueShippingAddress() {
        continueShipping.click();
    }

    public void continuePaymentMethod() {
        continuePayment.click();
    }

    public void confirmOrder() {
        confirmOrder.click();
    }
}