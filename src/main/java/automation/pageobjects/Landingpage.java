package automation.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import automation.AbstractComponents.Abstractcomponents;

public class Landingpage extends Abstractcomponents {

	WebDriver driver;

	public Landingpage(WebDriver driver) {

		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}


	// pageFactory

	@FindBy(id = "userEmail")
	WebElement userEmail;
	@FindBy(id = "userPassword")
	WebElement passKey;
	@FindBy(id = "login")
	WebElement submit;
	@FindBy(css="[class*='flyInOut']")
	WebElement eMessage;

	public Productcataloguepage loginApplication(String email, String password) {

		userEmail.sendKeys(email);
		passKey.sendKeys(password);
		submit.click();
		Productcataloguepage productCatalogue = new Productcataloguepage(driver);
		return productCatalogue;

	}
	
	public String errorMessage() {
		waitForWebElementToAppear(eMessage);
		
		return eMessage.getText();
	}

	public void goTo() {
		driver.get("https://rahulshettyacademy.com/client");
	}

}
