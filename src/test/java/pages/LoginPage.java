package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.BasePage;
import utils.Config;
import utils.WaitUtils;


public class LoginPage extends BasePage {
	WebDriver driver;
	WebDriverWait wait;
	 By username = By.id("username");
	    By password = By.id("password");
	    By loginBtn = By.xpath("//button[@type='submit']");
  
    public LoginPage(WebDriver driver)
    {
    
        this.driver = driver;
       wait = new WebDriverWait(driver,Duration.ofSeconds(20));
    }
    public void doLogin(String user, String pwd) throws InterruptedException 
    {
    
    	  log.info("Entering username");
        wait.until(ExpectedConditions.visibilityOfElementLocated(username)).sendKeys(user);
    	  log.info("Entering password");
        wait.until(ExpectedConditions.visibilityOfElementLocated(password)).sendKeys(pwd);
        log.info("Clicking login button");
        wait.until(ExpectedConditions.elementToBeClickable(loginBtn)).click();
//    	WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(10));
//  
//       wait.until(ExpectedConditions.visibilityOfElementLocated(username)).sendKeys(user);
//        
//       wait.until(ExpectedConditions.visibilityOfElementLocated(pass)).sendKeys(pwd);
//
//        driver.findElement(login).click();
// 
        WaitUtils.takeScreenshot(driver, "C:\\Users\\Dell\\eclipse-workspace\\Screenshot\\fullpage.png");
    
    }
}
   



