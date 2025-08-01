package utils;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import base.BaseClass;

public class ITestListenerClass extends BaseClass implements ITestListener {
	
	  private ExtentReports extent;
	  private ExtentTest test;
	
    public void onStart(ITestContext context) {
    	System.out.println("Listener started");
    	extent = Reports.getInstance();
    	//added comment
      }
    
	public void onTestSuccess(ITestResult result) {
		System.out.println("Successsss");
		test = extent.createTest(result.getName());
		test.log(Status.PASS, "Test:" + result.getName() + "passed");
	  }
	
	public void onTestFailure(ITestResult result) {
		TakesScreenshot ss = ((TakesScreenshot) BaseClass.driver);
		File screenshot = ss.getScreenshotAs(OutputType.FILE);
		String dest = System.getProperty("user.dir") + "/reports/screenshot.png";
		File destFile = new File(dest);
		
		try {
			FileUtils.copyFile(screenshot, destFile);
		} catch (IOException e) {
			
			e.printStackTrace();
		}
		
		test = extent.createTest(result.getName());
		test.addScreenCaptureFromPath(dest);
		test.log(Status.FAIL, "Test:" + result.getName() + "failed");
	  }
	
	public void onFinish(ITestContext context) {
			extent.flush();
		}
}
