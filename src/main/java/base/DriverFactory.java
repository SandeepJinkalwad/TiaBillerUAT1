package base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import utils.Config;

public class DriverFactory {

	
	private static WebDriver driver;
	
    public static WebDriver start() {
        if (driver == null) {
            driver = new FirefoxDriver();
            driver.manage().window().maximize();
        }
        return driver;

}
	
public static void stop() {
    if (driver != null) {
        driver.quit();
        driver = null;
    }
}
}