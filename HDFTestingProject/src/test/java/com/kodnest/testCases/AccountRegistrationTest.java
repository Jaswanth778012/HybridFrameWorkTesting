package com.kodnest.testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.kodnest.PageObjects.HomePage;
import com.kodnest.PageObjects.RegistrationPage;
import com.kodnest.testBase.BaseClass;

public class AccountRegistrationTest extends BaseClass{
	
	@Test(groups={"sanity", "master"})
	public void verify_account_registration()
	{
		logger.info("Starting Account Registration Test ");
		
		HomePage hp = new HomePage(driver);
		
		logger.info("Clicking on My Account");
		
		hp.myAccount();
		
		logger.info("Clicking on Register");
		
		hp.register();
		
		RegistrationPage rp = new RegistrationPage(driver);
		
		logger.info("Providing Details");
		
		rp.setFirstName("John");
		rp.setLastName("Doe");
		
		rp.setEmail(randomString()+"@gmail.com");
		rp.setPhone(randomNumber());
		
		rp.setPassword("test@123");
		rp.setConfirmPassword("test@123");
		
		rp.setPrivacy();
		rp.clickContinue();
		
		logger.info("Validating the results");
		
		String message = rp.checkMessage();
		
		Assert.assertEquals(message, "Your Account Has Been Created!");
		
		logger.info("Test Passed");
		
	}
}
