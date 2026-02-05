package LetShop.TestComponent;

import org.apache.maven.archetypes.SeleniumFrameworkdesign.Shopping_LoginPage;
import org.apache.maven.archetypes.SeleniumFrameworkdesign1.ProductCatalogue;
import org.apache.maven.archetypes.SeleniumFrameworkdesign1.SubmitOrder;
import org.testng.Assert;
import org.testng.annotations.Test;


public class ErrorValidations extends BaseTest {

    @Test
    public void LoginErrorValidations() {
        ProductCatalogue pc = s1.LoginActions("rahultina@gmail.com", "Rahultina@123");
        // Uncomment once implemented:
        // Assert.assertEquals(s1.getErrorMessage(), "Incorrect email or password.");
    }

    @Test
    public void ProductErrorValidations() {
        ProductCatalogue pc = s1.LoginActions("rahultina@gmail.com", "Rahultina@123");
        pc.addProductToCart("ZARA COAT 3");

        SubmitOrder st = pc.goToCart();
        boolean match = st.verifyProductDisplay("ZARA COAT 3");
        Assert.assertTrue(match, "Product not displayed in cart!");

        st.gotoCheckOutPage();
        // Add further assertions if needed
    }
}
