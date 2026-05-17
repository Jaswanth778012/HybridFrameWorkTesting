package com.kodnest.testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.kodnest.PageObjects.HomePage;
import com.kodnest.PageObjects.LoginPage;
import com.kodnest.PageObjects.MyAccountPage;
import com.kodnest.testBase.BaseClass;

public class LoginTest extends BaseClass {
	
	@Test(groups={"regression", "master"})
	public void verify_login()
	{
		logger.info("Starting Login Test");
		
		HomePage hp = new HomePage(driver);
		
		hp.myAccount();
		
		hp.login();
		
		logger.info("Navigated to Login Page");
		
		LoginPage lp = new LoginPage(driver);
		
		lp.sendEmail(properties.getProperty("email"));
		
		lp.sendPassword(properties.getProperty("password"));
		
		lp.clickLogin();
		
		logger.info("Credentials Entered");
		 
		String message = lp.checkMessage();
		
		Assert.assertEquals(message, "My Account");
		
		MyAccountPage ap = new MyAccountPage(driver);
		
		ap.clickMyAccount();
		
		ap.clickLogout();
		
		String logoutMessage = ap.checkMessage();
		
		Assert.assertEquals(logoutMessage, "Account Logout");
		
		logger.info("Test Passed");
	}

}
