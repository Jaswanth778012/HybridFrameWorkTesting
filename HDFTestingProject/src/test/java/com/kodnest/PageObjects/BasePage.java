package com.kodnest.PageObjects;

import org.openqa.selenium.WebDriver;

/**
 * Hello world!
 */
public class BasePage {
	
	WebDriver driver;
    
	BasePage(WebDriver driver)
	{
		this.driver = driver;
	}
}
