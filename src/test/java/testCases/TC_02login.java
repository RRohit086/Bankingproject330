package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC_02login extends BaseClass {
	
	@Test(groups = {"Sanity"})
	public void verifyLogin() throws InterruptedException {
		try {
			HomePage  homePage=new HomePage(driver);
		homePage.enterusername(p.getProperty("username"));
		homePage.enterpssword(p.getProperty("password"));
		homePage.clickonlogin();
		
		MyAccountPage myAccountPage=new MyAccountPage(driver);
		boolean targetPage=myAccountPage.isMyaccountPageexist();
		 // boolean targetPage = macc.isMyaccountPageexist();
          Assert.assertTrue(targetPage,"Welcome raghu123 raghu123");
          logger.info("Login test case passed!");
		}
		catch(Exception e) {
			 logger.error("Login test case failed due to exception: " + e.getMessage());
	            Assert.fail("Test case failed due to exception: " + e.getMessage());

			
		}
		Thread.sleep(2000);
		
	}
	@Test
	public void logout() {
		HomePage homePage=new HomePage(driver);
		homePage.clickonlogout();
	}

}
