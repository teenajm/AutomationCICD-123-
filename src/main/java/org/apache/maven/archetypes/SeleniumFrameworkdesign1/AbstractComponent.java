package org.apache.maven.archetypes.SeleniumFrameworkdesign1;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AbstractComponent {
	WebDriver driver;
	public SubmitOrder so;
	protected AbstractComponent(WebDriver driver){
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	@FindBy(xpath="//button[@routerlink='/dashboard/cart']")
	WebElement cartButton;
	@FindBy(xpath="//button[contains(text(),'ORDERS')]")
	public WebElement orderbutton;
public void waitElementToAppear(By findBy) {
	
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(findBy));
	
}

public void waitWebElementToappear(WebElement element) {
	
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
	wait.until(ExpectedConditions.visibilityOf(element));
	
}
public void waitForSpinnerToDisappear() {
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));
    wait.until(ExpectedConditions.invisibilityOfElementLocated(
        By.cssSelector(".ngx-spinner-overlay")
    ));
}

public SubmitOrder goToCart() {
    waitForSpinnerToDisappear();
    JavascriptExecutor js=(JavascriptExecutor)driver;
    js.executeScript("arguments[0].click()",cartButton);
    so=new SubmitOrder(driver);
    return so;
}
public OrderPage goToOrderPage() {
	orderbutton.click();
	OrderPage orderpage=new OrderPage(driver);
	return orderpage;
	
}

}
