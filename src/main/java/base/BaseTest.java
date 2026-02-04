package base;

import java.io.File;
import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import utils.Config;

public class BaseTest
{
	public static WebDriver driver;
	
	@BeforeSuite
	public void cleanLogs() 
	{
	    File log = new File("logs/automation.log");
	    if (log.exists()) 
	    {
	        log.delete();
	    }
	}

	 
	@BeforeTest
    public void setup() 
	{
		
        BaseDriver.init();
        BaseDriver.driver.get(BaseDriver.prop.getProperty("baseUrl"));
        driver = BaseDriver.driver;
    
    }

//@AfterTest
//public void tear() 
//{
//	  String timeout = System.getProperty("timeout"); // or property file key
//
//	    if (timeout != null && !timeout.isBlank()) {
//	        int t = Integer.parseInt(timeout);
//	        System.out.println("Timeout value: " + t);
//	    } else {
//	        System.out.println("Timeout not set, skipping parse");
//	    }
//
//	    if (driver != null) {
//	        driver.quit();
//	    }
//}
}