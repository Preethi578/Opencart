package testCases;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageOjects.Homepage;
import pageOjects.LoginPage;
import pageOjects.MyAccountPage;
import pageOjects.RegistrationPage;
import testBase.BaseClass;

public class TC002_LoginTest extends BaseClass{
	@Test(groups= {"regression","Master"})
	public void verify_account_registartion() {
		
		logger.info("**** Starting TC002_LoginTest ****");
		try {
			
			//Homepage
			Homepage hp=new Homepage(driver);
			hp.setMyAccount();
			hp.setLogin();
			
			//LoginPage
			LoginPage lp = new LoginPage(driver);
			lp.setEmail(p.getProperty("email"));
			lp.setPassword(p.getProperty("password"));
			lp.setLogin();
			
			//MyAccountPage
			MyAccountPage mp=new MyAccountPage(driver);
			//boolean targetpage=mp.isMyAccountExists();
			//Assert.assertTrue(targetpage);
			mp.isMyAccountExists();
			
		}
		catch(Exception e)
		{
			Assert.fail();
			
		
		
	}
		logger.info("*** Ended TC002_LoginTest ***" );


}
}
