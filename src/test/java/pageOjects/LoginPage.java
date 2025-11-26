package pageOjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {
	// constructor
	WebDriver driver;

	public LoginPage(WebDriver driver) {
		super(driver);

	}

	// Locators
	@FindBy(xpath = "//input[@id='input-email']")
	WebElement txtEmail;
	@FindBy(xpath = "//input[@id='input-password']")
	WebElement txtPassword;
	@FindBy(xpath = "//input[@value='Login']")
	WebElement clkLogin;

	// Actions
	public void setEmail(String email) {
		txtEmail.sendKeys(email);
	}

	public void setPassword(String pass) {
		txtPassword.sendKeys(pass);
	}

	public void setLogin() {
		clkLogin.click();
	}

}
