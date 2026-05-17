package com.kodnest.PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage{
	
	public HomePage(WebDriver driver)
	{
		super(driver);
	}
	
	By myAccount = By.xpath("//span[normalize-space()='My Account']");
	
	By register = By.linkText("Register");
	
	By login = By.linkText("Login");
	
	public void myAccount()
	{
		driver.findElement(myAccount).click();
	}
	
	public void register()
	{
		driver.findElement(register).click();
	}
	
	public void login()
	{
		driver.findElement(login).click();
	}
}
