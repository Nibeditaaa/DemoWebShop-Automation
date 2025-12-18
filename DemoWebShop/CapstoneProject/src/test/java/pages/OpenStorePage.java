package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import objectRepository.Locators;
import utils.Reporter;

public class OpenStorePage {
	WebDriver driver;
	WebDriverWait wait;
	ExtentTest test;
	
	public OpenStorePage(WebDriver driver, ExtentTest test) {
		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		this.test = test;
	}
	
	public void validateStore() {
		driver.findElement(Locators.shoppingCart).click();
		
		try {
			wait.until(ExpectedConditions.visibilityOfElementLocated(Locators.checkoutButton));
			Reporter.generateReport(driver, test, Status.PASS, "Product Store ");
		} catch (Exception e) {
			Reporter.generateReport(driver, test, Status.FAIL, "Product Store Failure");
			}
	}
}
