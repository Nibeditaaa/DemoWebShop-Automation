package stepDefinitions;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.RegisterPage;

public class RegisterSteps {
	WebDriver driver = Hooks.driver;
	ExtentTest test = Hooks.test;
	RegisterPage registerPage;

	@Given("the user is on the registration page")
	public void the_user_is_on_the_registration_page() {
		registerPage = new RegisterPage(driver, test);
	}

	@When("the user registers with valid details")
	public void the_user_registers_with_valid_details() {
		registerPage.registerUser();

	}

	@Then("the user account should be created successfully")
	public void the_user_account_should_be_created_successfully() {
		System.out.println("Account created ");
	}

	@Then("the user logs in using the registered email and password")
	public void the_user_logs_in_using_the_registered_email_and_password() {
		System.out.println("User log in with email ");
	}

	@When("the user registers with invalid details")
	public void the_user_registers_with_invalid_details() {

	}

	@Then("the user account should not be created successfully")
	public void the_user_account_should_not_be_created_successfully() {

	}

	@Given("the user is not on the registration page")
	public void the_user_is_not_on_the_registration_page() {

	}

	@Then("the user could not log in using the registered email and password")
	public void the_user_could_not_log_in_using_the_registered_email_and_password() {

	}

	@Then("user should try again")
	public void user_should_try_again() {
	}

}
