package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.BasePage;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class LoginPageTestScripts extends BaseClass {
		
		@Test(description = "valid login")
		public void test_ValidLogin()
		{
			logger.info("Starting TC_001_LoginTest");
			
			try
			{				
				HomePage hp=new HomePage(driver);
				
				hp.clickMyAccount();
							
				hp.clickLogin();
				
				logger.info("Cliked on Login link");
				
				LoginPage lp=new LoginPage(driver);
				
				lp.enterEmail(p.getProperty("valid.email")); 
				
				lp.enterPassword(p.getProperty("valid.password"));
				
				lp.clickLogin();
				
				MyAccountPage mycc=new MyAccountPage(driver);
				
				boolean targetpage=mycc.isMyAccountPageDisplayed();
							
				Assert.assertEquals(targetpage, true);
				
			}	
			catch(Exception e)
			{
				Assert.fail();
				logger.error("Test fail");
			}
			logger.info(" Finished TC_001_LoginTest");
			
	}
		
		@Test(description = "Invalid login")
		public void test_InvalidLogin()
		{
			logger.info("Starting TC_002_LoginTest");
			
			try
			{				
				HomePage hp=new HomePage(driver);
				
				hp.clickMyAccount();
							
				hp.clickLogin();
				
				logger.info("Cliked on Login link");
				
				LoginPage lp=new LoginPage(driver);
				
				lp.enterEmail(p.getProperty("invalid.email")); 
				
				lp.enterPassword(p.getProperty("invalid.password"));
				
				lp.clickLogin();
				
				MyAccountPage mycc=new MyAccountPage(driver);
				
				boolean targetpage=mycc.isMyAccountPageDisplayed();
							
				Assert.assertEquals(targetpage, true);
				
			}	
			catch(Exception e)
			{
				Assert.fail();
				logger.error("Test fail");
			}
			logger.info(" Finished TC_002_LoginTest");
			
	}
		
		
		@Test(description = "Both Field Empty login")
		public void test_BothfieldEmptyLogin()
		{
			logger.info("Starting TC_003_LoginTest");
			
			try
			{				
				HomePage hp=new HomePage(driver);
				
				hp.clickMyAccount();
							
				hp.clickLogin();
				
				logger.info("Cliked on Login link");
				
				LoginPage lp=new LoginPage(driver);
				
				lp.enterEmail(""); 
				
				lp.enterPassword("");
				
				lp.clickLogin();
				
				MyAccountPage mycc=new MyAccountPage(driver);
				
				boolean targetpage=mycc.isMyAccountPageDisplayed();
							
				Assert.assertEquals(targetpage, true);
				
			}	
			catch(Exception e)
			{
				Assert.fail();
				logger.error("Test fail");
			}
			logger.info(" Finished TC_003_LoginTest");
			
	}
		
		@Test(description = "Password Field Empty login")
		public void test_PasswordfieldEmptyLogin()
		{
			logger.info("Starting TC_004_LoginTest");
			
			try
			{				
				HomePage hp=new HomePage(driver);
				
				hp.clickMyAccount();
							
				hp.clickLogin();
				
				logger.info("Cliked on Login link");
				
				LoginPage lp=new LoginPage(driver);
				
				lp.enterEmail(p.getProperty("valid.email")); 
				
				lp.enterPassword("");
				
				lp.clickLogin();
				
				MyAccountPage mycc=new MyAccountPage(driver);
				
				boolean targetpage=mycc.isMyAccountPageDisplayed();
							
				Assert.assertEquals(targetpage, true);
				
			}	
			catch(Exception e)
			{
				Assert.fail();
				logger.error("Test fail");
			}
			logger.info(" Finished TC_004_LoginTest");
			
	}
		
		@Test(description = "Email filed Field Empty login")
		public void test_EmailfieldEmptyLogin()
		{
			logger.info("Starting TC_005_LoginTest");
			
			try
			{				
				HomePage hp=new HomePage(driver);
				
				hp.clickMyAccount();
							
				hp.clickLogin();
				
				logger.info("Cliked on Login link");
				
				LoginPage lp=new LoginPage(driver);
				
				lp.enterEmail(""); 
				
				lp.enterPassword(p.getProperty("valid.password"));
				
				lp.clickLogin();
				
				MyAccountPage mycc=new MyAccountPage(driver);
				
				boolean targetpage=mycc.isMyAccountPageDisplayed();
							
				Assert.assertEquals(targetpage, true);
				
			}	
			catch(Exception e)
			{
				Assert.fail();
				logger.error("Test fail");
			}
			logger.info(" Finished TC_005_LoginTest");
			
	}

}
