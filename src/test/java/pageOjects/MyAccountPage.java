package pageOjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountPage extends BasePage {
	// constructor
	WebDriver driver;

	public MyAccountPage(WebDriver driver) {
		super(driver);

	}

	// Locators
	@FindBy(xpath = "//h2[normalize-space()='My Account'")
	WebElement msgHeading;
	@FindBy(xpath = "//a[@class='list-group-item'][normalize-space()='Logout']")
	WebElement clkLogout;

	// Actions
	public void setLogout() {
		clkLogout.click();
	}

	public boolean isMyAccountExists() {
		try {

			// return msgHeading.isDisplayed();
			String msg = msgHeading.getText();
			if (msg.equals("My Account")) {
				return true;
			} else {
				return false;
			}
		} catch (Exception e) {
			return false;
		}
	}
	
	public boolean isMyAccountExists1() {
		try {

			return msgHeading.isDisplayed();
			
		} catch (Exception e) {
			return false;
		}
	}

}
