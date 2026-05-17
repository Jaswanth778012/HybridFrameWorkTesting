package com.kodnest.PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage{
	
	public LoginPage(WebDriver driver)
	{
		super(driver);
		
	}
	
	By email = By.id("input-email");
	
	By password = By.id("input-password");
	
	By loginBtn = By.xpath("//input[@value='Login']");
	
	By message = By.xpath("//h2[normalize-space()='My Account']");
	
	public void sendEmail(String email_input)
	{
		driver.findElement(email).sendKeys(email_input);
	}
	
	public void sendPassword(String password_input)
	{
		driver.findElement(password).sendKeys(password_input);
	}
	
	public void clickLogin()
	{
		driver.findElement(loginBtn).click();
	}
	
	public String checkMessage()
	{
		return driver.findElement(message).getText();
	}
}
