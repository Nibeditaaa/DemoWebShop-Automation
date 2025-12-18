package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import objectRepository.Locators;
import utils.Reporter;

public class LogoutPage {
	WebDriver driver;
	WebDriverWait wait;
	ExtentTest test;

	public LogoutPage(WebDriver driver, ExtentTest test) {
		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		this.test = test;
	}

	public void validateLogout() {

		driver.findElement(Locators.logoutButton).click();

		try {
			wait.until(ExpectedConditions.visibilityOfElementLocated(Locators.clickLoginBtn));
			Reporter.generateReport(driver, test, Status.PASS, "Logout Successful ");
		} catch (Exception e) {
			Reporter.generateReport(driver, test, Status.FAIL, "Logout Failure");
		}
	}
}
