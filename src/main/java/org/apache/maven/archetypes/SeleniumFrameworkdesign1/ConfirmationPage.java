package org.apache.maven.archetypes.SeleniumFrameworkdesign1;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ConfirmationPage extends AbstractComponent{

	protected ConfirmationPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
		PageFactory.initElements(driver, this);
		
	}
	@FindBy(xpath="//h1[@class='hero-primary']")
	WebElement confirmMessage;
public String verifyConfirmationMessage() {
	return confirmMessage.getText();
	
}
}
