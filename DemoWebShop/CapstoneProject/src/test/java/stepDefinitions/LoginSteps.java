package stepDefinitions;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoginPage;
import pages.LogoutPage;

public class LoginSteps {

	WebDriver driver = Hooks.driver;
	ExtentTest test = Hooks.test;
	LoginPage loginPage;
	LogoutPage logoutPage;

	@Given("the user is on Login")
	public void the_user_is_on_login() {
		String actUrl = driver.getCurrentUrl();
		Assert.assertEquals("https://demowebshop.tricentis.com/", actUrl);
	}

	@When("the user enter email as {string} and password {string} and click login button")
	public void the_user_enter_email_as_and_password_and_click_login_button(String email, String password) {
		loginPage = new LoginPage(driver, test);
		loginPage.validateLogin(email, password);
	}

	@Then("user should validate logout button")
	public void user_should_validate_logout_button() {
		System.out.println("Login success ");
	}

	@Then("the user validates the error message")
	public void the_user_validates_the_error_message() {
		System.out.println("Login failed ");
	}

}
