package testCases;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.SearchResultsPage;
import testBase.BaseClass;

public class ProductFilterTestScript extends BaseClass {
	
	
	@Test(description="Price Low to High")
    public void verifySortByPriceLowtoHigh() {
		
		logger.info("Starting TC_014_verifySortByPriceLowtoHigh");

        SearchResultsPage srp = new SearchResultsPage(driver);

        srp.searchProduct("Mac");

        srp.selectSortOption("Price (Low > High)");

        List<Double> uiPrices = srp.getProductPrices();

        List<Double> expected = new ArrayList<>(uiPrices);
        Collections.sort(expected);

        Assert.assertEquals(uiPrices, expected, "Price sorting failed");
        
        logger.info("Completing TC_014_verifySortByPriceLowtoHigh");
    }
	
    @Test(description="verifySortByPriceHightoLow")
    public void verifySortByPriceHightoLow() {
    	logger.info("Starting TC_015_verifySortByPriceHightoLow");

        SearchResultsPage srp = new SearchResultsPage(driver);

     
        srp.searchProduct("Mac");

        
        srp.selectSortOption("Price (High > Low)");

    
        List<Double> uiPrices = srp.getProductPrices();

        List<Double> expectedPrices = new ArrayList<>(uiPrices);
        expectedPrices.sort(Collections.reverseOrder());

        Assert.assertEquals(
            uiPrices,
            expectedPrices,
            "Price sorting High → Low failed");
        logger.info("Starting TC_015_verifySortByPrieHightoLow");
    }
}
	
