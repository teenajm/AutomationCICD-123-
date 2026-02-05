package org.apache.maven.archetypes.SeleniumFrameworkdesign1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SubmitOrder extends AbstractComponent {

    public SubmitOrder(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath="//button[contains(text(),'Checkout')]")
    WebElement checkoutButton;

    @FindBy(xpath="//div[@class='cartSection']/h3")
    List<WebElement> ele4;

    // Verify if a product is displayed in the cart
    public boolean verifyProductDisplay(String productName) {  
        waitElementToAppear(By.xpath("//div[@class='cartSection']/h3"));
        return ele4.stream()
                   .anyMatch(product -> product.getText().equalsIgnoreCase(productName));
    }

    // Go to checkout page
    public CheckoutPage gotoCheckOutPage() {
        checkoutButton.click();
        return new CheckoutPage(driver);
    }
}


