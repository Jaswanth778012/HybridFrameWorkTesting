package com.kodnest.PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegistrationPage extends BasePage {
	
	public RegistrationPage(WebDriver driver)
	{
		super(driver);
	}
	
	By firstName = By.id("input-firstname");
	
	By lastName = By.id("input-lastname");
	
	By email = By.id("input-email");
	
	By phone = By.id("input-telephone");
	
	By password = By.id("input-password");
	
	By confirmPass = By.id("input-confirm");
	
	By privacy = By.xpath("//input[@name='agree']");
	
	By continueBtn = By.xpath("//a[normalize-space()='Continue']");
	
	By message = By.xpath("//h1[normalize-space()='Your Account Has Been Created!']");
	
	public void setFirstName(String firstname)
	{
		driver.findElement(firstName).sendKeys(firstname);
	}
	
	public void setLastName(String lastname)
	{
		driver.findElement(lastName).sendKeys(lastname);
	}
	
	public void setEmail(String email_input)
	{
		driver.findElement(email).sendKeys(email_input);
	}
	
	public void setPhone(String phone_input)
	{
		driver.findElement(phone).sendKeys(phone_input);
	}
	
	public void setPassword(String password_input)
	{
		driver.findElement(password).sendKeys(password_input);
	}
	
	public void setConfirmPassword(String confirmPassword)
	{
		driver.findElement(confirmPass).sendKeys(confirmPassword);
	}
	
	public void setPrivacy()
	{
		driver.findElement(privacy).click();
	}
	
	public void clickContinue()
	{
		driver.findElement(continueBtn).click();
	}
	
	public String checkMessage()
	{
		return driver.findElement(message).getText();
	}
	
	

}
