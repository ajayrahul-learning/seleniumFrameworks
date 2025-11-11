package automation.pageobjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import automation.AbstractComponents.Abstractcomponents;

public class CartPage extends Abstractcomponents {

	WebDriver driver;

	public CartPage(WebDriver driver) {

		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(css = ".totalRow button")
	WebElement checkOutEle;

	@FindBy(css = ".cartSection h3")
	private List<WebElement> cartList;

	public Boolean cartCheckList(String productName) {
		Boolean match = cartList.stream().anyMatch(c -> c.getText().equalsIgnoreCase(productName));

		return match;

	}

	public CheckOutPage checkOutClick() {
		checkOutEle.click();

		return new CheckOutPage(driver);
	}

}
