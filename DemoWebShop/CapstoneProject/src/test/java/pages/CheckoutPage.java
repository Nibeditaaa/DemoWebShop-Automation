package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import objectRepository.Locators;
import utils.Reporter;

public class CheckoutPage {
	WebDriver driver;
	WebDriverWait wait;
	ExtentTest test;
	
	public CheckoutPage(WebDriver driver, ExtentTest test) {
		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		this.test = test;
	}
	
	public void validateCheckout() {
		
		driver.findElement(Locators.termsOfService).click();
		driver.findElement(Locators.checkoutButton).click();
		
		try {
			wait.until(ExpectedConditions.visibilityOfElementLocated(Locators.checkoutConfirmation));
			Reporter.generateReport(driver, test, Status.PASS, "Product Checkout Done ");
		} catch (Exception e) {
			Reporter.generateReport(driver, test, Status.FAIL, "Product Checkout Failure");
			}
	}
}
