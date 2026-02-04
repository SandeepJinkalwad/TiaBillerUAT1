package base;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
//import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseDriver {
	
    public static WebDriver driver;
    public static Properties prop = new Properties();

    public static void init() 
    {

        // Load config once
        try (FileInputStream fis =
                 new FileInputStream("src/test/resources/config.properties")) 
        {
            prop.load(fis);
        } catch (Exception e) {
            throw new RuntimeException("config.properties not found", e);
        }

        // Setup driver (ONLY this)
        WebDriverManager.firefoxdriver().setup();

        // Firefox performance tuning
        FirefoxOptions options = new FirefoxOptions();
        options.setPageLoadStrategy(PageLoadStrategy.EAGER);
        options.addArguments("-private");
     
        options.addPreference("dom.webnotifications.enabled", false);
        options.addPreference("browser.tabs.animate", false);
        options.addPreference("ui.prefersReducedMotion", 1);
        options.addPreference("media.autoplay.default", 0);

        // IMPORTANT: pass options
        driver = new FirefoxDriver(options);

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(java.time.Duration.ZERO);
    }

    public static void quit() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }

}
