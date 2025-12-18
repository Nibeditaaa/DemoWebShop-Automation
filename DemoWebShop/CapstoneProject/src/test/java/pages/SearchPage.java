package pages;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.ExtentTest;

import objectRepository.Locators;
public class SearchPage {
	
	WebDriverWait wait;
	ExtentTest test;
	 

	     WebDriver driver;

	    
	    public SearchPage(WebDriver driver, ExtentTest test) {
	    	this.driver = driver;
			wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			this.test = test;
		}

		

	    // Actions
	    public  void searchInvalidProduct(String productName) {
	        driver.findElement(Locators.searchInput).clear();
	        driver.findElement(Locators.searchInput).sendKeys(productName);
	        driver.findElement(Locators.searchButton).click();
	        
	    }

	   

}
