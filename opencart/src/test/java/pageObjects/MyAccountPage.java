package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountPage extends BasePage {

    public MyAccountPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(linkText = "Logout")
    WebElement logoutLink;

    @FindBy(linkText = "Edit your account information")
    WebElement editAccount;

    public boolean isMyAccountPageDisplayed() {
        return logoutLink.isDisplayed();
    }

    public void clickLogout() {
        logoutLink.click();
    }
}