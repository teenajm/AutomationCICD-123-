package org.apache.maven.archetypes.SeleniumFrameworkdesign;

import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;

import io.github.bonigarcia.wdm.WebDriverManager;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SeleniumCompleteShoopingcart {
	public static void main(String args[]) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		String pswd="Rahultina@123";
//driver.get("https://rahulshettyacademy.com/client/#/auth/login");
driver.manage().window().maximize();
driver.findElement(By.xpath("//a[contains(text(),'Register here')]")).click();
driver.findElement(By.id("firstName")).sendKeys("Rahul");
driver.findElement(By.cssSelector("#lastName")).sendKeys("Tina");
driver.findElement(By.xpath("//label[contains(text(),'Email')]/following::input[1]")).sendKeys("rahultina@gmail.com");
driver.findElement(By.id("userMobile")).sendKeys("7890477678");
WebElement ele=driver.findElement(By.xpath("//label[contains(text(),'Occupation')]/following::select"));
Select select=new Select(ele);
select.selectByVisibleText("Student");
driver.findElement(By.xpath("//input[@value='Male']")).click();
driver.findElement(By.xpath("//input[@id='userPassword']")).sendKeys(pswd);
driver.findElement(By.xpath("//input[@id='confirmPassword']")).sendKeys(pswd);
driver.findElement(By.xpath("//input[@type='checkbox']")).click();
driver.findElement(By.xpath("//input[@type='submit']")).click();

}}
