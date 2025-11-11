package automation.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import automation.AbstractComponents.Abstractcomponents;

public class CheckOutPage extends Abstractcomponents {

	WebDriver driver;

	public CheckOutPage(WebDriver driver) {

		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	@FindBy(css = "[placeholder='Select Country']")
	WebElement countryKey;

	@FindBy(xpath = "(//button[contains(@class,'ta-item')])[2]")
	WebElement countrySelect;

	@FindBy(css = ".action__submit")
	WebElement submit;

	By countryListVisible = By.cssSelector(".ta-results");

	public void selectCountry(String countryName) {
		Actions act = new Actions(driver);
		act.sendKeys(countryKey, countryName).build().perform();

		waitForElementToAppear(countryListVisible);
		countrySelect.click();

	}

	public confirmationPage submitCheckOut() {
		submit.click();
		return new confirmationPage(driver);
	}
}
