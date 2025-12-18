package pages;



import java.time.Duration;


import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import objectRepository.Locators;
import utils.Reporter;

public class BillingPage {
	WebDriver driver;
	WebDriverWait wait;
	ExtentTest test;

	public BillingPage(WebDriver driver, ExtentTest test) {
		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		this.test = test;
	}

	public void validateAddress() {

		WebElement countryDropdown = driver.findElement(Locators.selectCountry);

		Select selectCountry = new Select(countryDropdown);

		selectCountry.selectByVisibleText("India");

		driver.findElement(Locators.city).sendKeys("Odisha");
		driver.findElement(Locators.address).sendKeys("Jajpur");
		driver.findElement(Locators.zipCode).sendKeys("755019");
		driver.findElement(Locators.phoneNumber).sendKeys("7537899755");
		driver.findElement(Locators.continueButton1).click();


//		Shipping address button
		wait.until(ExpectedConditions.visibilityOfElementLocated(Locators.continueButton2));
		driver.findElement(Locators.continueButton2).click();
			

//		Shipping method button
		wait.until(ExpectedConditions.visibilityOfElementLocated(Locators.continueButton3));
		driver.findElement(Locators.continueButton3).click();

//		Payment method button
		wait.until(ExpectedConditions.visibilityOfElementLocated(Locators.continueButton4));
		driver.findElement(Locators.continueButton4).click();

//		Payment information button
		wait.until(ExpectedConditions.visibilityOfElementLocated(Locators.continueButton5));
		driver.findElement(Locators.continueButton5).click();

//		confirm order button
		WebElement confirmButton = driver.findElement(Locators.confirmOrder);

		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("arguments[0].scrollIntoView()", confirmButton);

		wait.until(ExpectedConditions.visibilityOfElementLocated(Locators.confirmOrder));

		confirmButton.click();

		try {
			wait.until(ExpectedConditions.visibilityOfElementLocated(Locators.orderPlaced));
			Reporter.generateReport(driver, test, Status.PASS, "Billing address and Order placed Succes");
		} catch (Exception e) {
			Reporter.generateReport(driver, test, Status.FAIL, "Billing address and Order placed Succes Failure");
		}
	}
}
