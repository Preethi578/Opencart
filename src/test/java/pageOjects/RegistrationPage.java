package pageOjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegistrationPage extends BasePage {

	// constructor
	WebDriver driver;

	public RegistrationPage(WebDriver driver) {
		super(driver);

	}

	// Locators

	@FindBy(xpath = "//input[@id='input-firstname']")
	WebElement txtUsername;
	@FindBy(xpath = "//input[@id='input-lastname']")
	WebElement txtLastname;
	@FindBy(xpath = "//input[@id='input-email']")
	WebElement txtEmail;
	@FindBy(xpath = "//input[@id='input-telephone']")
	WebElement txtTelephone;
	@FindBy(xpath = "//input[@id='input-password']")
	WebElement txtPassword;
	@FindBy(xpath = "//input[@id='input-confirm']")
	WebElement txtCPassword;
	@FindBy(xpath = "//input[@name='agree']")
	WebElement clkAgree;
	@FindBy(xpath = "//input[@value='Continue']")
	WebElement clkContinue;
	@FindBy(xpath="//div[@class='alert alert-danger alert-dismissible']")
	WebElement msgConfirmation;

	// Actions
	public void setFirstname(String fname) {
		txtUsername.sendKeys(fname);
	}
	public void setLastname(String lname) {
		txtLastname.sendKeys(lname);
	}

	public void setEmail(String mail) {
		txtEmail.sendKeys(mail);
	}

	public void setTelephone(String phoneno) {
		txtTelephone.sendKeys(phoneno);
	}

	public void setPassword(String pass) {
		txtPassword.sendKeys(pass);
	}

	public void setConfirmPassword(String cpass) {
		txtCPassword.sendKeys(cpass);
	}

	public void setAgree() {
		clkAgree.click();
	}
	public void setContinue() {
		clkContinue.click();
	}
	public String setConfirmation()
	{
		try
		{
		return	 msgConfirmation.getText();
		}
		catch(Exception e)
		{
			return e.getMessage();
		}
	}


	
	}


