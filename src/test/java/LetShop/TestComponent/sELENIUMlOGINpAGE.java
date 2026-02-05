package LetShop.TestComponent;


import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import javax.accessibility.AccessibleStateSet;

import org.apache.commons.io.FileUtils;
import org.apache.maven.archetypes.SeleniumFrameworkdesign.Shopping_LoginPage;
import org.apache.maven.archetypes.SeleniumFrameworkdesign1.AbstractComponent;
import org.apache.maven.archetypes.SeleniumFrameworkdesign1.CheckoutPage;
import org.apache.maven.archetypes.SeleniumFrameworkdesign1.ConfirmationPage;
import org.apache.maven.archetypes.SeleniumFrameworkdesign1.OrderPage;
import org.apache.maven.archetypes.SeleniumFrameworkdesign1.ProductCatalogue;
import org.apache.maven.archetypes.SeleniumFrameworkdesign1.SubmitOrder;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(LetShop.TestComponent.Listeners.class)
public class sELENIUMlOGINpAGE extends BaseTest {
	   String productName = "ZARA COAT 3";
	    


@Test(dataProvider="getData")
public void submitOrder(HashMap<String, String> input) throws IOException {
 
	productName = input.get("productName");

    ProductCatalogue pc = s1.LoginActions(
            input.get("email"),
            input.get("Password")
    );

    pc.addProductToCart(productName);

    SubmitOrder st = pc.goToCart();
    boolean match = st.verifyProductDisplay(productName);
    Assert.assertTrue(match, "Product not found in cart!");

    CheckoutPage cp = st.gotoCheckOutPage();
    cp.selectCountry("India");
    
    ConfirmationPage con = cp.submitButton();
    String message = con.verifyConfirmationMessage();
    Assert.assertEquals("THANKYOU FOR THE ORDER.",message);
}
@Test(dependsOnMethods= {"submitOrder"})
public void orderHistoryTest()
{ProductCatalogue pc = s1.LoginActions("rahultina@gmail.com", "Rahultina@123");
OrderPage orderpage=pc.goToOrderPage();
Assert.assertTrue(orderpage.verifyOrderDisplay(productName));
	
	}

@DataProvider
public Object[][] getData() throws IOException{
	List<HashMap<String,String>>data =getJsonDataToMap(System.getProperty("user.dir")
            + "\\src\\main\\java\\LetsShop\\data\\PurchaseOrder.json");
	return new Object[][] {{data.get(0)},{data.get(1)}};
	//return new Object[][] {{"rahultina@gmail.com","Rahultina@123","ZARA COAT 3"},{"shetty@gmail.com","Iamking@000","ADIDAS ORIGINAL"}};
}
}