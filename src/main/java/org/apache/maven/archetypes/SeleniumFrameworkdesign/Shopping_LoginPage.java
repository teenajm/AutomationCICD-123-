package org.apache.maven.archetypes.SeleniumFrameworkdesign;

import org.apache.maven.archetypes.SeleniumFrameworkdesign1.AbstractComponent;
import org.apache.maven.archetypes.SeleniumFrameworkdesign1.ProductCatalogue;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Shopping_LoginPage extends AbstractComponent{
public ProductCatalogue pc;
	WebDriver driver;
	public Shopping_LoginPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
@FindBy(xpath="//label[contains(text(),'Email')]/following::input[1]")
WebElement userName;
@FindBy(xpath="//input[@id='userPassword']")
WebElement Password;;
@FindBy(xpath="//input[@type='submit']")
WebElement submit;
@FindBy(css="[class*='flyInOut']")
WebElement errorMessage;
public ProductCatalogue LoginActions(String username,String password) {
	pc=new ProductCatalogue(driver);
	userName.sendKeys(username);
	Password.sendKeys(password);
	submit.click();
    return pc;
}
public void goTo() {
	driver.get("https://rahulshettyacademy.com/client/#/auth/login");
}
public String getErrorMessage() {
	waitWebElementToappear(errorMessage);
	return errorMessage.getText();
	
}
}
