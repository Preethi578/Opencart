package testCases;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.*;
import org.apache.logging.log4j.message.Message;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageOjects.Homepage;
import pageOjects.RegistrationPage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass {

	@Test(groups= {"Sanity","Master"})
	public void verify_account_registartion() {
		logger.info("**** Starting TC001_AccountRegistrationTest ****");
		try {
			Homepage hp = new Homepage(driver);
			hp.setMyAccount();
			logger.info("Clicked on MyAccount Link");
			hp.setRegister();
			logger.info("Clicked on Register Link");
			RegistrationPage rp = new RegistrationPage(driver);
			logger.info("Providing customer details");
			rp.setFirstname(randomString().toUpperCase());
			rp.setLastname(randomString().toUpperCase());
			rp.setEmail(randomString() + "@gmail.com");
			rp.setTelephone(randomNumber());
			String passwordvalue = randomPassword();
			rp.setPassword(passwordvalue);
			rp.setConfirmPassword(passwordvalue);
			rp.setAgree();
			rp.setContinue();
			logger.info("Validating expected Message...");
			String cnmsg = rp.setConfirmation();
			if(cnmsg.equals("Warning:E-Mail address is already registered"))
					{
				Assert.assertTrue(true);
					}
			else
			{
				logger.error("Test Failed ....");
				logger.debug("Debug logs..");	
			}
			//Assert.assertNotEquals("cnmsg", "Warning:E-Mail address is already registered");
		} catch (Exception e) {
			//logger.error("Test Failed ....");
			//logger.debug("Debug logs..");
			Assert.fail();
		}
		logger.info("*** Ended TC001_AccountRegistrationTest ***");

	}

}
