package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import objectRepository.Locators;
import utils.Reporter;

public class AddToCartPage {
	WebDriver driver;
	WebDriverWait wait;
	ExtentTest test;

	public AddToCartPage(WebDriver driver, ExtentTest test) {
		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		this.test = test;
	}

	public void validateProduct() {
		wait.until(ExpectedConditions.visibilityOfElementLocated(Locators.addToCartBtn));
		driver.findElement(Locators.addToCartBtn).click();

		try {
			wait.until(ExpectedConditions.visibilityOfElementLocated(Locators.closeAddedmsg));
			Reporter.generateReport(driver, test, Status.PASS, "Product Added ");
		} catch (Exception e) {
			Reporter.generateReport(driver, test, Status.FAIL, "Product addition Failure");
		}
	}
}
