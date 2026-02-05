package LetShop.TestComponent;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import LetShop.Resources.ExtendReportsng;

public class Listeners extends BaseTest implements ITestListener {
	ExtentTest test;

	ExtentReports extent=ExtendReportsng.getReportObject();
	ThreadLocal<ExtentTest> extentTest=new ThreadLocal<>();
	 
	  

	
	public void onTestStart(ITestResult result)
	{
		test= extent.createTest(result.getMethod().getMethodName());
		extentTest.set(test);
	}
	public void onTestSuccess(ITestResult result)
	{
	
	extentTest.get().log(Status.PASS, "test sucess");
		
		}
		
			
	public void onTestFailure(ITestResult result)
	{
		 String Filepath = null;
	extentTest.get().fail(result.getThrowable());
	try {
		driver=(WebDriver) result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
	} catch (IllegalArgumentException | IllegalAccessException | NoSuchFieldException | SecurityException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	try {
		Filepath=getScreenshot(result.getMethod().getMethodName(),driver);
	} catch (IOException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
			}
	extentTest.get().addScreenCaptureFromPath(Filepath, result.getMethod().getMethodName());}
	public void onTestSkipped(ITestResult result)
	{
			System.out.println("Text Skipped..");
			}
	public void onFinish(ITestContext context) {
		extent.flush();
	}
}
