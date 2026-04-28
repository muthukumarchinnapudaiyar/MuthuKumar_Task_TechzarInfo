package testCases;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class LogOutTestScript extends BaseClass  {

	@Test(description="Logout")
	
	public void LogoutClick() {
		 HomePage hp = new HomePage(driver);
	        hp.clickMyAccount();
	        hp.clickLogin();
	       LoginPage lp = new LoginPage(driver);
	        lp.enterEmail("muthukumar@.com");
	        lp.enterPassword("Muthu@123");
	        lp.clickLogin();
	        
	        MyAccountPage myAcc = new MyAccountPage(driver);
	        Assert.assertTrue(myAcc.isMyAccountPageDisplayed(), "Login failed");
	        hp.clickMyAccount();
	        myAcc.clickLogout();
	        
	        Assert.assertEquals(true,driver.findElement(By.linkText("Login")));

	    }
	}
