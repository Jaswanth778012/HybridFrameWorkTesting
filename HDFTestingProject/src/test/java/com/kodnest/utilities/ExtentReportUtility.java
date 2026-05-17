package com.kodnest.utilities;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.kodnest.testBase.BaseClass;

public class ExtentReportUtility implements ITestListener{
	
	public ExtentSparkReporter sparkReporter;

    public ExtentReports extent;

    public ExtentTest test;
    
    public void onStart(ITestContext context)
    {
    	sparkReporter = new ExtentSparkReporter(System.getProperty("user.dir") + "/reports/myreport.html");
    	
    	sparkReporter.config().setReportName("Open Cart Automation");
    	sparkReporter.config().setDocumentTitle("Automation Report");
    	sparkReporter.config().setTheme(Theme.DARK);
    	
    	extent = new ExtentReports();
    	
    	extent.attachReporter(sparkReporter);
    	
    	extent.setSystemInfo("Tester", "Jaswanth");
    	extent.setSystemInfo("Os", "Windows");
    	
    }
    
    public void onTestSuccess(ITestResult result)
    {
    	test = extent.createTest(result.getName());
    	
    	test.assignCategory(result.getMethod().getGroups());
    	
    	test.pass("Test Passed");
    }
    
    public void onTestFailure(ITestResult result)
    {
    	test = extent.createTest(result.getName());
    	
    	test.assignCategory(result.getMethod().getGroups());
    	
    	test.fail(result.getThrowable());
    	
    	try 
    	{
    		String imgPath = new BaseClass().captureScreenshot(result.getName());
    		
    		test.addScreenCaptureFromPath(imgPath);
    	}
    	catch(Exception e)
    	{
    		e.printStackTrace();
    	}
    }
    
    public void onTestSkipped(ITestResult result)
    {
    	test = extent.createTest(result.getName());
    	
    	test.assignCategory(result.getMethod().getGroups());
    	
    	test.skip("Test Skipped");
    }
    
    public void onFinish(ITestContext context)
    {
    	extent.flush();
    }
    
}
