package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.ProductDetailsPage;
import testBase.BaseClass;

public class CartPageTestScripts extends BaseClass {
	
	@Test(description="Add to cart for valid")
	public void addProductToCartValid() {
		logger.info("Starting TC_019_addProductToCartValid");

        ProductDetailsPage pdp = new ProductDetailsPage(driver);

        pdp.setQuantity("1");
        pdp.clickAddToCart();

        // Simple validation
        String page = driver.getPageSource();

        Assert.assertTrue(page.contains("Success"), "Success message not displayed");
        logger.info("Completed TC_019_addProductToCartValid");
    }
	
	public class TC_AddToCart_Validation extends BaseClass {

	    @Test
	    public void addProductWithoutSelectingOption() {
	    	logger.info("Starting TC_020_addProductToCart without selection");

	        driver.get("https://demo.opencart.com/index.php?route=product/product&product_id=40"); // iPhone

	        ProductDetailsPage pdp = new ProductDetailsPage(driver);

	        pdp.clickAddToCart();

	        Assert.assertTrue(
	            driver.getPageSource().contains("required"),
	            "Validation message not displayed");
	        logger.info("Completed TC_020_addProductToCart without selection");
	    }
	
	}
	
}
