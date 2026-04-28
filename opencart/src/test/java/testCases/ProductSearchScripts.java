package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.SearchResultsPage;
import testBase.BaseClass;

public class ProductSearchScripts extends BaseClass {
	
	@Test(description="Search valid products")
	
	public void search_validProduct() {
		
		logger.info("Starting TC_010_validProduct");
		
		SearchResultsPage sresults=new SearchResultsPage(driver);
		
		sresults.selectProduct("iPhone");

        SearchResultsPage srp = new SearchResultsPage(driver);

        boolean status = srp.isProductDisplayed("iPhone");

        Assert.assertTrue(status, "Product not found in search results");
        logger.info(" Finished TC_010_search_validProduct");
    }
	
@Test(description="Search Invalid products")
	
	public void search_InvalidProduct() {
		
		logger.info("Starting TC_014_InvalidProduct");
		
		SearchResultsPage sresults=new SearchResultsPage(driver);
		
		sresults.selectProduct("xyznotaproduct999");

        SearchResultsPage srp = new SearchResultsPage(driver);

        boolean status = srp.isNoProductMessageDisplayed();

        Assert.assertTrue(status, "Invalid search message not displayed");
        logger.info(" Finished TC_014_search_InvalidProduct");
 
    }
		
	}
	
	
