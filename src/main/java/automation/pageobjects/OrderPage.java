package automation.pageobjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import automation.AbstractComponents.Abstractcomponents;

public class OrderPage extends Abstractcomponents {

	WebDriver driver;

	public OrderPage(WebDriver driver) {

		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}


	@FindBy(css = "tr td:nth-child(3)")
	 List<WebElement> nameList;


	public Boolean verifyCheckList(String productName) {
		Boolean match = nameList.stream().anyMatch(c -> c.getText().equalsIgnoreCase(productName));

		return match;

	}



}
