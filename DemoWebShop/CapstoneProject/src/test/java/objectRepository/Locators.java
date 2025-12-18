package objectRepository;

import org.openqa.selenium.By;

public class Locators {
	
//	locators for account creation
	public static By clickRegisterBtn = By.className("ico-register");
	public static By firstName = By.xpath("//input[@id='FirstName']");
	public static By lastName = By.xpath("//input[@id='LastName']");
	public static By email = By.xpath("//input[@id='Email']");
	public static By RegisterPassword = By.xpath("//input[@id='Password']");
	public static By confirmPassword = By.xpath("//input[@id='ConfirmPassword']");
	public static By register = By.id("register-button");
	public static By clickContinue = By.xpath("//input[@value='Continue']");
	
	
//	locators for login page
	public static By clickLoginBtn = By.className("ico-login");
	public static By userName = By.id("Email");
	public static By password = By.id("Password");
	public static By loginButton = By.xpath("//input[@value='Log in']");
	public static By logoutButton = By.className("ico-logout");
	
//	locators to select product
	public static By selectProduct = By.xpath("//h2/a[contains(text(), '14.1-inch Laptop')]");

	// Locators to search page
    public static By searchInput = By.id("small-searchterms");
    public static By searchButton = By.cssSelector("input.button-1.search-box-button");
    public static By errorMessage = By.cssSelector("div.no-result");
	
	public static By addToCartBtn = By.xpath("//input[@id='add-to-cart-button-31']");
	
//	locators for add to cart
	public static By closeAddedmsg = By.className("close");
	
//	locators to open Product store
	public static By shoppingCart = By.xpath("(//span[@class='cart-label'])[1]");
	
//	locators for checkout process|
	public static By termsOfService = By.xpath("//input[@id='termsofservice']");
	public static By checkoutButton = By.xpath("//button[@id='checkout']");
	public static By checkoutConfirmation = By.xpath("(//div[@class='step-title'])[1]");
	
//	locators for billing address
	public static By firstNameAddress = By.xpath("//input[@id='BillingNewAddress_FirstName']");
	public static By lastNameAddress = By.xpath("//input[@id='BillingNewAddress_LastName']");
	public static By addressEmail = By.xpath("//input[@id='BillingNewAddress_Email']");
	public static By selectCountry = By.xpath("//select[@id='BillingNewAddress_CountryId']");
	public static By city = By.xpath("//input[@id='BillingNewAddress_City']");
	public static By address = By.xpath("//input[@id='BillingNewAddress_Address1']");
	public static By zipCode = By.xpath("//input[@id='BillingNewAddress_ZipPostalCode']");
	public static By phoneNumber = By.xpath("//input[@id='BillingNewAddress_PhoneNumber']");
	public static By continueButton1 = By.xpath("(//input[@title='Continue'])[1]");
	
//	locators for shipping address
	public static By continueButton2 = By.xpath("(//input[@value='Continue'])[2]");
	public static By continueButton3 = By.xpath("(//input[@value='Continue'])[3]");
	public static By continueButton4 = By.xpath("(//input[@value='Continue'])[4]");
	public static By continueButton5 = By.xpath("(//input[@value='Continue'])[5]");
	
	public static By confirmOrder = By.xpath("//input[@value='Confirm']");
	
	public static By orderPlaced = By.cssSelector("div.title");
}