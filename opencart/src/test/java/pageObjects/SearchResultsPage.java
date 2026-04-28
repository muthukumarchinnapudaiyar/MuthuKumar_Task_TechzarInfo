package pageObjects;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SearchResultsPage extends BasePage {

    public SearchResultsPage(WebDriver driver) {
        super(driver);
    }

    // 🔹 Elements
    @FindBy(css = "#content .product-thumb")
    private List<WebElement> productThumbnails;

    @FindBy(css = "#content p")
    private WebElement noResultMessage;

    @FindBy(id = "input-sort")
    private WebElement sortDropdown;

    @FindBy(id = "input-limit")
    private WebElement limitDropdown;

    @FindBy(css = ".product-thumb .caption h4 a")
    private List<WebElement> productNames;

    @FindBy(css = ".product-thumb .price")
    private List<WebElement> productPrices;

    @FindBy(id = "button-search")
    private WebElement searchButton;

    @FindBy(id = "input-search")
    private WebElement searchInputBox;

    // 🔹 Utility wait
    private void waitForProducts() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfAllElements(productNames));
    }

    // 🔹 Actions

    public void searchProduct(String product) {
        searchInputBox.clear();
        searchInputBox.sendKeys(product);
        searchButton.click();
    }

    public void selectProduct(String productName) {
        for (WebElement product : productNames) {
            if (product.getText().equalsIgnoreCase(productName)) {
                product.click();
                break;
            }
        }
    }

    public boolean isProductDisplayed(String productName) {
        for (WebElement product : productNames) {
            if (product.getText().equalsIgnoreCase(productName)) {
                return true;
            }
        }
        return false;
    }

    public boolean isNoProductMessageDisplayed() {
        try {
            return noResultMessage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // 🔹 Sort methods
    public void selectSortOption(String visibleText) {
        Select sort = new Select(sortDropdown);
        sort.selectByVisibleText(visibleText);
        waitForProducts();
    }

    public void selectLimit(String visibleText) {
        Select limit = new Select(limitDropdown);
        limit.selectByVisibleText(visibleText);
        waitForProducts();
    }

    // 🔹 Data extraction

    public List<String> getProductNames() {
        waitForProducts();
        List<String> names = new ArrayList<>();
        for (WebElement e : productNames) {
            names.add(e.getText().trim());
        }
        return names;
    }

    public List<Double> getProductPrices() {
        waitForProducts();
        List<Double> prices = new ArrayList<>();

        for (WebElement e : productPrices) {
            String text = e.getText().replaceAll("[^0-9.]", "");
            if (!text.isEmpty()) {
                prices.add(Double.parseDouble(text));
            }
        }
        return prices;
    }
}