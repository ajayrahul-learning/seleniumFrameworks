package automation.tests;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import automation.TestComponents.Basetests;
import automation.pageobjects.CartPage;
import automation.pageobjects.CheckOutPage;
import automation.pageobjects.OrderPage;
import automation.pageobjects.Productcataloguepage;
import automation.pageobjects.confirmationPage;

public class SubmitOrderTest extends Basetests {

	String productName = "ADIDAS ORIGINAL";

	@Test(dataProvider = "getData", groups = { "purhcaseOrder" })
	public void submitOrder(HashMap<String, String> input) throws IOException {

		Productcataloguepage productCatalogue = landingPage.loginApplication(input.get("email"), input.get("password"));
		@SuppressWarnings("unused")
		List<WebElement> productsList = productCatalogue.getProductList();
		productCatalogue.addProductToCart(input.get("productName"));
		CartPage cartpage = productCatalogue.gotoCartPage();

		Boolean match = cartpage.cartCheckList(input.get("productName"));
		Assert.assertTrue(match);
		CheckOutPage checkoutpage = cartpage.checkOutClick();
		checkoutpage.selectCountry("India");
		confirmationPage confirmationpage = checkoutpage.submitCheckOut();

		String confirmationMessage = confirmationpage.getConfirmationMessage();

		Assert.assertTrue(confirmationMessage.equalsIgnoreCase("Thankyou for the order."));

	}

	@Test(dependsOnMethods = { "submitOrder" })
	public void orderHistoryTest() {

		Productcataloguepage productCatalogue = landingPage.loginApplication("rahulshettyexample@gmail.com",
				"#Rahulshetty@1");
		OrderPage orderPage = productCatalogue.gotoOrdersPrags();
		Boolean nameList = orderPage.verifyCheckList(productName);

		Assert.assertTrue(nameList, productName);

	}
	


	@DataProvider
	public Object[][] getData() throws IOException {

		List<HashMap<String, String>> data = getJsonDataToMap(
				System.getProperty("user.dir") + "" + "//src//test//java//automation//data//PurchaseOrder.json");

		return new Object[][] { { data.get(0) }, { data.get(1) } };

//		HashMap<String,String> map = new HashMap<String,String>();
//		map.put("email", "rahulshettyexample@gmail.com");
//		map.put("password", "#Rahulshetty@1");
//		map.put("productName", "ADIDAS ORIGINAL");
//		
//		HashMap<String,String> map1 = new HashMap<String,String>();
//		map1.put("email", "rahulshettyexample2@gmail.com");
//		map1.put("password", "Iamking@000");
//		map1.put("productName", "ZARA COAT 3");

		/*
		 * return new Object[][]
		 * {{"rahulshettyexample@gmail.com","#Rahulshetty@1","ADIDAS ORIGINAL"},
		 * {"rahulshettyexample2@gmail.com","Iamking@000","ZARA COAT 3"}};
		 */
	}

}
