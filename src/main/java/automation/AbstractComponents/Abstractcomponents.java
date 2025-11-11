package automation.AbstractComponents;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import automation.pageobjects.CartPage;
import automation.pageobjects.OrderPage;

public class Abstractcomponents {

	WebDriver driver;

	public Abstractcomponents(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(css = "[routerlink*='cart']")
	WebElement Cart;
	
	@FindBy(css="[routerlink*='myorders']")
	WebElement myOrders;
	
	public OrderPage gotoOrdersPrags() {
		myOrders.click();
		OrderPage orderPage = new OrderPage(driver);
		return orderPage;
		
	}

	public CartPage gotoCartPage() {
		Cart.click();
		CartPage cartPage = new CartPage(driver);
		return cartPage;
	}

	public void waitForElementToAppear(By findBy) {

		WebDriverWait eWait = new WebDriverWait(driver, Duration.ofSeconds(5));
		eWait.until(ExpectedConditions.visibilityOfElementLocated(findBy));
	}
	
	public void waitForWebElementToAppear(WebElement webEle) {

		WebDriverWait eWait = new WebDriverWait(driver, Duration.ofSeconds(5));
		eWait.until(ExpectedConditions.visibilityOf(webEle));
	}

	public void waitForElementToDisappear(WebElement webEle) {

		WebDriverWait eWait = new WebDriverWait(driver, Duration.ofSeconds(5));
		eWait.until(ExpectedConditions.invisibilityOf(webEle));

	}

}
