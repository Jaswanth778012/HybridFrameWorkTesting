package com.kodnest.testBase;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;
import java.util.Random;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass {
	
	public static WebDriver driver;
	public Logger logger;
	public Properties properties;
	
	@BeforeClass(groups={"sanity", "regression","master"})
	@Parameters({"browser"})
	public void setUp(String browser) throws IOException
	{
		FileInputStream file = new FileInputStream("./src/test/resources/config.properties");
		
		properties = new Properties();
		
		properties.load(file);
		
		logger = LogManager.getLogger(this.getClass());
		
		switch(browser.toLowerCase())
		{
			case "chrome": driver = new ChromeDriver(); break;
			
			case "edge" : driver = new EdgeDriver(); break;
			
			case "firefox": driver = new FirefoxDriver(); break;
			
			default: System.out.println("Invalid Browser");
		}
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://tutorialsninja.com/demo/index.php?route=common/home");
		
		logger.info("Browser Launched");
		
		driver.manage().window().maximize();
	}
	
	@AfterClass(groups={"sanity","regression","master"})
	public void quit()
	{
		driver.quit();
		logger.info("Browser and session closed");
	}
	
	public String randomString()
	{
		String alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXUYZ";
		
		StringBuilder builder = new StringBuilder();
		
		Random random = new Random();
		
		for(int i=0; i < 6; i++)
		{
			builder.append(alphabet.charAt(random.nextInt(alphabet.length())));
		}
		
		return builder.toString();
	}
	
	public String randomNumber()
	{
		Random random = new Random();
		
		int number = random.nextInt(99999);
		
		return String.valueOf(number);
	}
	
	public static String captureScreenshot(String testName)
	        throws IOException {

	    String timestamp =
	            new SimpleDateFormat("yyyyMMddhhmmss")
	                    .format(new Date());

	    TakesScreenshot ts =
	            (TakesScreenshot) driver;

	    File sourceFile =
	            ts.getScreenshotAs(OutputType.FILE);

	    String targetFilePath =
	            System.getProperty("user.dir")
	                    + "\\screenshots\\"
	                    + testName + "_"
	                    + timestamp + ".png";

	    File destFile =
	            new File(targetFilePath);

	    sourceFile.renameTo(destFile);

	    return targetFilePath;
	}

}
