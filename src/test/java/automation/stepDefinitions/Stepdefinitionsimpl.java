package automation.stepDefinitions;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;

import automation.TestComponents.Basetests;
import automation.pageobjects.CartPage;
import automation.pageobjects.CheckOutPage;
import automation.pageobjects.Landingpage;
import automation.pageobjects.Productcataloguepage;
import automation.pageobjects.confirmationPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Stepdefinitionsimpl extends Basetests{
	
	public Landingpage landingPage; 
	public Productcataloguepage productCatalogue;
	public confirmationPage confirmationpage;
	
	@Given("I landend on Ecommerce Page")
	public void I_landed_on_Ecommerce_Page () throws IOException {
	landingPage=launchingpage();
	}
	//-> to represent it is form of regex /regular expression
	@Given("^Logged in with username (.+) and password (.+)$") 
	public void logged_in_with_username_and_password(String username, String password) {
		
		 productCatalogue = landingPage.loginApplication(username, password);
	}
	
	@When("^I add product\\s+(.+)\\s+from Cart$")
	public void i_add_product_to_cart(String productname) {
		@SuppressWarnings("unused")
		List<WebElement> productsList = productCatalogue.getProductList();
		productCatalogue.addProductToCart(productname);
		
	}
	
	@When("^checkout (.+) and submit the order$")
	public void checkout_submit_order(String productname) {
		
		CartPage cartpage = productCatalogue.gotoCartPage();

		Boolean match = cartpage.cartCheckList(productname);
		Assert.assertTrue(match);
		CheckOutPage checkoutpage = cartpage.checkOutClick();
		checkoutpage.selectCountry("India");
		confirmationpage = checkoutpage.submitCheckOut();
	}
	
	@Then("{string} message is displayed on ConfirmationPage")
	public void message_displayed_confirmation_page(String string) {

		String confirmationMessage = confirmationpage.getConfirmationMessage();
		Assert.assertTrue(confirmationMessage.equalsIgnoreCase(string));
	}
	
	@Then("{string} message is displayed.")
	public void message_is_displayed(String string) {
		Assert.assertEquals("Incorrect email or password.", landingPage.errorMessage());
		driver.close();
		}
		
	}
	
	



