package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import Utilities.DataProviders;
import pageOjects.Homepage;
import pageOjects.LoginPage;
import pageOjects.MyAccountPage;
import testBase.BaseClass;

public class TC003_LoginDDT extends BaseClass {
	
	
	@Test(dataProvider="LoginData",dataProviderClass=DataProviders.class)
	public void verify_loginDDT(String email, String pwd, String exp)
	{
		
		logger.info("*** Starting TC003_LoginDDT ***");
		try 
		{
		//Homepage
		Homepage hp=new Homepage(driver);
		hp.setMyAccount();
		hp.setLogin();
		
		//LoginPage
		LoginPage lp = new LoginPage(driver);
		lp.setEmail(email);
		lp.setPassword(pwd);
		lp.setLogin();
		
		//MyAccountPage
		MyAccountPage mp=new MyAccountPage(driver);
		boolean targetpage=mp.isMyAccountExists();
		//Assert.assertTrue(targetpage);
		//mp.isMyAccountExists();
		
		/*Data is valid  -login success -test pass - logout
						  login failed - test fail
		Data is invalid - login success - test fail -logout
						  login failed - test pass*/
		if(exp.equals("Valid"))
		{
			if(targetpage==true)
			{
				Assert.assertTrue(true);
				mp.setLogout();
			}
			else
			{
				Assert.assertTrue(false);
			}
		}
		
		if(exp.equals("Invalid"))
		{
			if(targetpage==true)
			{
				Assert.assertTrue(false);
				mp.setLogout();
			}
			else
			{
				Assert.assertTrue(true);
			}
		}
	}
		catch(Exception e) {
			Assert.fail();
		}
		
		logger.info("*** Starting TC003_LoginDDT ..***");
		
	}

}
