package testBase;

import java.io.File;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.*;

public class BaseClass {

	public static WebDriver driver;
	public Logger logger; // log4j
	public Properties p;

	@BeforeClass(groups = { "Sanity", "regression", "Master" })
	@Parameters({ "os", "browser" })
	public void setUp(String os, String br) throws Exception {

		// Loading config.properties file
		FileReader file = new FileReader("./src//test//resources//config.properties");
		p = new Properties();
		p.load(file);
		logger = LogManager.getLogger(this.getClass());// log4j

		// for standalone application
		if (p.getProperty("execution_env").equalsIgnoreCase("remote")) {
			DesiredCapabilities capabilities = new DesiredCapabilities();
			// capabilities.setPlatform(Platform.WIN11);
			// capabilities.setBrowserName("chrome");

			// os
			if (os.equalsIgnoreCase("windows")) {
				capabilities.setPlatform(Platform.WIN11);
			} else if (os.equalsIgnoreCase("mac")) {
				capabilities.setPlatform(Platform.MAC);
			} else {
				System.out.println("No matching os");
				return;
			}

			// browser

			switch (br.toLowerCase()) {
			case "chrome":
				capabilities.setBrowserName("chrome");
				break;
			case "edge":
				capabilities.setBrowserName("MicrosoftEdge");
				break;
			case "firefox":
				capabilities.setBrowserName("firefox");
				break;
			default:
				System.out.println(" No Matching browser..");
				return;// it will come out from execution; }

			}
			driver=new RemoteWebDriver(new URL("http://192.168.0.106:4444/"),capabilities);
		}
		
		
		//execution command is local
		if (p.getProperty("execution_env").equalsIgnoreCase("local")) 
		{
			switch (br.toLowerCase()) {
			case "chrome":
				driver = new ChromeDriver();
				break;
			case "edge":
				driver = new EdgeDriver();
				break;
			case "firefox":
				driver = new FirefoxDriver();
				break;
			default:
				System.out.println(" Invalid browser name..");
				return;// it will come out from execution; }

			}
		}
		
		// driver=new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(p.getProperty("appUrl"));// reading url from properties file
		driver.manage().window().maximize();
	}

	@AfterClass(groups = { "Sanity", "regression", "Master" })
	public void breakDown() {
		driver.quit();
	}

	public String randomString() {
		@SuppressWarnings("deprecation")
		String randomStringvalue = RandomStringUtils.randomAlphabetic(5);
		return randomStringvalue;
	}

	public String randomNumber() {
		@SuppressWarnings("deprecation")
		String randomNumbervalue = RandomStringUtils.randomNumeric(10);
		return randomNumbervalue;
	}

	public String randomPassword() {
		@SuppressWarnings("deprecation")
		String randomStringvalue = RandomStringUtils.randomAlphabetic(5);
		String randomNumbervalue = RandomStringUtils.randomNumeric(10);
		return randomStringvalue + randomNumbervalue;
	}

	public String captureScreen(String tname) throws IOException {
		String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());

		TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
		File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);

		String targetFilePath = System.getProperty("user.dir") + "\\screenshots\\" + tname + "_" + timeStamp + ".png";
		File targetFile = new File(targetFilePath);

		sourceFile.renameTo(targetFile);
		return targetFilePath;

	}

}
