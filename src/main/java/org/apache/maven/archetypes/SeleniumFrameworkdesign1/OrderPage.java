package org.apache.maven.archetypes.SeleniumFrameworkdesign1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class OrderPage extends AbstractComponent {
@FindBy(xpath="//tr/td[2]")
List<WebElement> orderlist;
	protected OrderPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	public boolean verifyOrderDisplay(String ProductName) {
	boolean match1=orderlist.stream().anyMatch(product->product.getText().equalsIgnoreCase(ProductName));
		return match1;
		
	}

}
