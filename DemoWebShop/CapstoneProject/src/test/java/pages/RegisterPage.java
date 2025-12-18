package pages;

import java.time.Duration;
import java.util.Random;

import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import objectRepository.Locators;
import utils.Reporter;

public class RegisterPage {
	WebDriver driver;
	WebDriverWait wait;
	ExtentTest test;
	public static String generatedEmail;
	public static final String password = "Test@123";

	public RegisterPage(WebDriver driver, ExtentTest test) {
		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		this.test = test;
	}

	public void registerUser() {

		driver.findElement(Locators.clickRegisterBtn).click();
		driver.findElement(Locators.firstName).sendKeys("Test");
		;
		driver.findElement(Locators.lastName).sendKeys("User");

		// Generate unique email
		generatedEmail = "testuser" + new Random().nextInt(10000) + "@example.com";
		driver.findElement(Locators.email).sendKeys(generatedEmail);

		driver.findElement(Locators.RegisterPassword).sendKeys(password);
		driver.findElement(Locators.confirmPassword).sendKeys(password);

		driver.findElement(Locators.register).click();
		try {
			wait.until(ExpectedConditions.visibilityOfElementLocated(Locators.clickContinue));
			driver.findElement(Locators.clickContinue).click();
			Reporter.generateReport(driver, test, Status.PASS, "Account created and login successfully");
		} catch (TimeoutException te) {
			Reporter.generateReport(driver, test, Status.FAIL, "Account creation failed");
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
}
