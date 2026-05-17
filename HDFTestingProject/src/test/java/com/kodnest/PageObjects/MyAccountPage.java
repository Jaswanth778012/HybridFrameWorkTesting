package com.kodnest.PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MyAccountPage extends BasePage {
	
	public MyAccountPage(WebDriver driver)
	{
		super(driver);
	}
	
	By myAccount = By.xpath("//span[normalize-space()='My Account']");
	
	By logout = By.linkText("Logout");
	
	By message = By.xpath("//h1[normalize-space()='Account Logout']");
	
	By continueBtn = By.xpath("//a[normalize-space()='Continue']");
	
	public void clickMyAccount()
	{
		driver.findElement(myAccount).click();
	}
	
	public void clickLogout()
	{
		driver.findElement(logout).click();
	}
	
	public String checkMessage()
	{
		return driver.findElement(message).getText();
	}
	
	public void clickContinue()
	{
		driver.findElement(continueBtn).click();
	}
	
	 public boolean isMyAccountPageExists() {

	        try {

	            return driver.findElement(myAccount)
	                    .isDisplayed();

	        } catch(Exception e) {

	            return false;
	        }
	    }
	
}
