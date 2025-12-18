package utils;

import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Base {
	public static WebDriver driver;

	public void launchBrowser() {
		Properties prop = PropertyReader.readProperties();

		String broswerName = prop.getProperty("Browser");

		if (broswerName.equalsIgnoreCase("chrome")) {

			driver = new ChromeDriver();

		} else if (broswerName.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		} else if (broswerName.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		} else {
			System.out.println("Invalid broswer name, recheck it!");
		}

		driver.manage().window().maximize();
		driver.get(prop.getProperty("URL"));
	}
}
