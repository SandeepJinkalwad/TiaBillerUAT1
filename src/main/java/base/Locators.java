package base;

import java.time.Duration;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utils.WaitUtils;

public class Locators 
{
	static WebDriver driver;
	private static Logger logger = LogManager.getLogger(Locators.class);
	
	
	 public Locators(WebDriver driver, Logger logger) {
	        this.driver = driver;
	        this.logger = logger;
	 }
	       
	public static void selectDropdownByVisibleText(By dropdownBtn, String text) 
	{
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));  // <<< REQUIRED
    
	    logger.info("Selecting from dropdown => " + text);

	    try {
	        // Wait until all options become visible
	        List<WebElement> options = wait.until(
	                ExpectedConditions.visibilityOfAllElementsLocatedBy(dropdownBtn)
	        );

	        logger.info("Total options found: " + options.size());

	        for (WebElement opt : options) {
	            String value = opt.getText().trim();

	            logger.info("Option: " + value);

	            if (value.equalsIgnoreCase(text.trim())) {
	                WaitUtils.javascriptexecutor(driver, opt);
	                logger.info("🔥 Selected → " + text);
	                return;
	            }
	        }

	        logger.error("❌ Dropdown value NOT found → " + text);

	    } catch (StaleElementReferenceException stale) {
	        logger.warn("Stale detected, retrying selection...");

	        List<WebElement> retryOptions = driver.findElements(dropdownBtn);

	        for (WebElement opt : retryOptions) {
	            if (opt.getText().trim().equalsIgnoreCase(text.trim())) {
	                WaitUtils.javascriptexecutor(driver, opt);
	                logger.info("🔥 Selected (Retry) → " + text);
	                return;
	            }
	        }

	    } catch (Exception e) {
	        logger.error("Dropdown selection failed → " + e.getMessage());
	    }
	}

}
