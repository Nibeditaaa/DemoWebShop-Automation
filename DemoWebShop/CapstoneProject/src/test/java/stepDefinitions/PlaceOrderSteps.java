package stepDefinitions;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.AddToCartPage;
import pages.BillingPage;
import pages.CheckoutPage;
import pages.OpenStorePage;
import pages.SearchPage;
import pages.SelectPage;

public class PlaceOrderSteps {

	WebDriver driver = Hooks.driver;
	ExtentTest test = Hooks.test;

	@When("the user select the product")
	public void the_user_select_the() {
		SelectPage selectProduct = new SelectPage(driver, test);
		selectProduct.validateProductSelected();
	}
	@When("the user search the product")
	public void the_user_search_the_product() {
		SearchPage searchPage = new SearchPage(driver, test);
		searchPage.searchInvalidProduct("Books");
	}
	@Then("the user should see the error message {string}")
	public void the_user_should_see_the_error_message(String string) {

	}
	@When("adds the product to the cart")
	public void adds_the_product_to_the_cart() {
		AddToCartPage addToCart = new AddToCartPage(driver, test);
		addToCart.validateProduct();
	}
	@Then("the product should be visible in the cart")
	public void the_product_should_be_visible_in_the_cart() {
		OpenStorePage openStorePage = new OpenStorePage(driver, test);
		openStorePage.validateStore();
	}
	@When("the user proceeds to checkout")
	public void the_user_proceeds_to_checkout() {
		CheckoutPage checkoutPage = new CheckoutPage(driver, test);
		checkoutPage.validateCheckout();
	}
	@Then("the user should see the message {string}")
	public void the_user_should_see_the_message(String string) {
		System.out.println("Your order has been successfully processed!");
	}
	@When("selects shipping address and payment methods")
	public void selects_shipping_and_payment_methods() {
		BillingPage addressPage = new BillingPage(driver, test);
		addressPage.validateAddress();
	}
	@Then("confirms the order")
	public void confirms_the_order() {
		System.out.println("Order confirmed");
	}
}
