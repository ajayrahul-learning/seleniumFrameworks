package automation.tests;

import org.testng.annotations.Test;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import automation.TestComponents.Basetests;
import automation.TestComponents.Retry;
import automation.pageobjects.CartPage;
import automation.pageobjects.Productcataloguepage;

public class ErrorValidationTest extends Basetests {

	@Test(groups= {"ErrorHandling"},retryAnalyzer=Retry.class)
	public void loginError() throws IOException {

		landingPage.loginApplication("rahulshettyexample1@gmail.com", "#Rahulshetty@1");

		Assert.assertEquals("Incorrect email or password.", landingPage.errorMessage());

	}
	
	@Test
	public void productErrorCart() {
		String productName = "ADIDAS ORIGINAL";
		Productcataloguepage productCatalogue = landingPage.loginApplication("rahulshettyexample@gmail.com",
				"#Rahulshetty@1");
		@SuppressWarnings("unused")
		List<WebElement> productsList = productCatalogue.getProductList();
		productCatalogue.addProductToCart(productName);
		CartPage cartpage = productCatalogue.gotoCartPage();

		Boolean match = cartpage.cartCheckList("ADIDAS ORIGINAL1");
		Assert.assertFalse(match);
	}

}
