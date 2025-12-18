package pages;

import java.time.Duration;

import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import objectRepository.Locators;
import utils.Reporter;

public class LoginPage {
	WebDriver driver;
	WebDriverWait wait;
	ExtentTest test;

	public LoginPage(WebDriver driver, ExtentTest test) {
		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		this.test = test;
	}

	public void validateLogin(String username, String pwd) {

		driver.findElement(Locators.clickLoginBtn).click();

		wait.until(ExpectedConditions.visibilityOfElementLocated(Locators.loginButton));

		driver.findElement(Locators.userName).sendKeys(username);

		driver.findElement(Locators.password).sendKeys(pwd);

		driver.findElement(Locators.loginButton).click();
//		Explicit wait to verify
		try {
			wait.until(ExpectedConditions.visibilityOfElementLocated(Locators.logoutButton));

			Reporter.generateReport(driver, test, Status.PASS, "Login successful");
		} catch (TimeoutException te) {
			Reporter.generateReport(driver, test, Status.FAIL, "Login Failure");
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
}
