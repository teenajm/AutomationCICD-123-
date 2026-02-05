package LetShop.Resources;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import io.github.bonigarcia.wdm.WebDriverManager;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;


public class ExtendReportsng {
	public static ExtentReports getReportObject() {
	 String loc = System.getProperty("user.dir") + "\\reports\\index.html";
	 ExtentSparkReporter reporter = new ExtentSparkReporter(loc);
     // Initialize the class-level ExtentReports
     ExtentReports extend = new ExtentReports();  // <-- no 'ExtentReports' here
     extend.attachReporter(reporter);
     extend.setSystemInfo("Tester", "Rahul Teena");

     reporter.config().setReportName("Web Automation Results");
     reporter.config().setDocumentTitle("Test Results");
     return extend;
}
	}
