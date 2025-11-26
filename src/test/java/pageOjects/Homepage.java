package pageOjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Homepage extends BasePage{
	
	//constructor
	WebDriver driver;
	public Homepage(WebDriver driver){
		super(driver);
		
	}
	
	//Locators
	@FindBy(xpath="//a[@title='My Account']")
	WebElement lnkMyAccount;
	@FindBy(xpath="//a[normalize-space()='Register']")
	WebElement lnkRegister;
	@FindBy(xpath="//a[normalize-space()='Login']")
	WebElement lnkLogin;
	
	
	
	//Actions
	public void setMyAccount()
	{
		lnkMyAccount.click();
	}
	
	public void setRegister()
	{
		lnkRegister.click();
	}
	
	public void setLogin()
	{
		lnkLogin.click();
	}


}
