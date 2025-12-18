package pages;

import java.time.Duration;


import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.ExtentTest;


import objectRepository.Locators;



public class SelectPage {
	WebDriver driver;
	WebDriverWait wait;
	ExtentTest test;
	
	public SelectPage(WebDriver driver, ExtentTest test) {
		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		this.test = test;
	}
	
	public void validateProductSelected() {
		   driver.get("https://demowebshop.tricentis.com/notebooks");
		WebElement product = wait.until(ExpectedConditions.visibilityOfElementLocated(Locators.selectProduct));

		
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("arguments[0].scrollIntoView()", product);
		
		//wait.until(ExpectedConditions.visibilityOfElementLocated(Locators.selectProduct));
		
		product.click();
		
		try {
			wait.until(ExpectedConditions.visibilityOfElementLocated(Locators.addToCartBtn));

		} catch (Exception e) {

			}
	}
	
	
}


	
	

