package org.apache.maven.archetypes.SeleniumFrameworkdesign1;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CheckoutPage  extends AbstractComponent {

	public CheckoutPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
		PageFactory.initElements(driver, this);
	}
	@FindBy(css="[placeholder='Select Country']")
	WebElement Country;
	@FindBy(xpath="//a[contains(text(),'Place Order ')]")
	WebElement submit;
@FindBy(xpath="//button[contains(@class,'ta-item') and normalize-space()='India']")
WebElement SelectCountry;
@FindBy(css = "[placeholder='Select Country']")
WebElement countryInput;
@FindBy(css = ".ta-results button")
List<WebElement> countryOptions;
	public void selectCountry(String countryName) {
        countryInput.sendKeys(countryName);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfAllElements(countryOptions));

        for (WebElement option : countryOptions) {
            if (option.getText().equalsIgnoreCase(countryName)) {
                option.click();
                break;
            }
        }
    }

public ConfirmationPage submitButton() {
	submit.click();  
	return new ConfirmationPage(driver);
}
}
