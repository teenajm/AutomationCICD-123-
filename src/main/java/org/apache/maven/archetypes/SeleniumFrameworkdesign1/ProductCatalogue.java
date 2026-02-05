package org.apache.maven.archetypes.SeleniumFrameworkdesign1;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductCatalogue extends AbstractComponent {
	
	public ProductCatalogue(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver,this);
		// TODO Auto-generated constructor stub
	}
	
	@FindBy(xpath="//div[@class='card-body']/h5/b")
	 List<WebElement> products;
	public List<WebElement> ProductList()
	{
		waitElementToAppear(By.xpath("//div[@class='card-body']/h5/b"));
		return products;
		}
	public WebElement getProductName(String Productname) {
		ProductList();

		for(WebElement el:products) {
			if(el.getText().equalsIgnoreCase(Productname)) {
				System.out.println(el.getText());
			return el;
			}
		}
		return null;
	}
	public void addProductToCart(String productName) {

	    WebElement productTitle = getProductName(productName);

	    if (productTitle == null) {
	        throw new RuntimeException("Product not found: " + productName);
	    }

	    // Move from <b> → h5 → card-body
	    WebElement productContainer = productTitle.findElement(
	        By.xpath("./ancestor::div[@class='card-body']")
	    );

	    WebElement addToCart = productContainer.findElement(
	        By.xpath(".//button[contains(text(),'Add To Cart')]")
	    );

	    JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript(
	        "arguments[0].scrollIntoView({block:'center'});",
	        addToCart
	    );

	   
	    try {
	        addToCart.click();
	    } catch (ElementClickInterceptedException e) {
	        js.executeScript("arguments[0].click();", addToCart);
	    }
	
	}

	
}
