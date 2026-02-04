package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.BasePage;
import utils.UiStability;
import utils.WaitUtils;

public class PreBilling extends BasePage
{
	WebDriver driver;
	WebDriverWait wait;
	WebElement select;

    // Correct constructor
    public PreBilling(WebDriver driver) 
    {
    
        this.driver = driver;
   	    this.wait = new WebDriverWait(driver, Duration.ofSeconds(8));
    }
	public void clickpre() throws InterruptedException 
	{
		log.info("Clicking the prebilling Logo");
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("MuiBackdrop-root")));
		WaitUtils.stabilizeUI(driver);
		select=wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(By.xpath("(//button[@type='button'])[2]"))));
		UiStability.waitForUiToStabilize(driver, select);
		new Actions(driver).moveToElement(select).pause(Duration.ofMillis(500)).click().perform();
//		.click();
		//wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//button[@type='button'])[2]"))).click();
	   // Thread.sleep(1000);
		//WaitUtils.javascriptexecutor(driver, select);
		log.info("Clicked the prebilling Logo");
		
		
	}
	
	public void practicename() throws InterruptedException
	{
		log.info("selecting the practice name");
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("MuiBackdrop-root")));
		select=wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(By.xpath("(//button[@class='MuiButtonBase-root MuiIconButton-root MuiIconButton-sizeMedium MuiAutocomplete-popupIndicator css-15ep634'])[1]"))));
		 UiStability.waitForUiToStabilize(driver,select);
		 select.click();
		// UiStability.waitForUiToStabilize(driver,select);
		//select.click();
		//new Actions(driver).moveToElement(select).pause(Duration.ofMillis(100)).click().perform();
		//select=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//button[@type='button'])[10]")));
		//select.click();
	
		//WaitUtils.javascriptexecutor(driver, select);
		
				
			List<WebElement> opts = driver.findElements(By.xpath("//*[@role='option']"));
			
			for (WebElement o : opts) {
				System.out.println(o.getText());
			}
			
			//wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//li[contains(.,'Balance')]")));
			//wait.until(ExpectedConditions.visibilityOfElementLocated(select));
			select=wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(By.xpath("//li[contains(.,'Balance')]"))));
			//UiStability.waitForUiToStabilize(driver, select);
			select.click();
			//WaitUtils.stabilizeUI(driver);
			log.info("Selected the PracticeName");
			
	}
			
	

	
	public void serviceLocation() 
	{
		log.info("Selecting the Service Location");
		  wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("MuiBackdrop-root")));
		  WaitUtils.stabilizeUI(driver);
		 wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(By.xpath("//input[@name='hospital']")))).click();
		 // new Actions(driver).moveToElement(select).pause(Duration.ofMillis(100)).click().perform();
		// select=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='hospital']")));
		 
		// select.click();
		 
		List<WebElement> opts = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//*[@role='option']")));
		
		for (WebElement o : opts) {
			System.out.println(o.getText());

		}
		select=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//li[contains(.,'Growth')]")));
		WaitUtils.stabilizeUI(driver);
		select.click();
		log.info("Selected the Service Location");
		
		//String choose = "Growth University RL"; // pick one from printed list

//		for (WebElement opt : opts) {
//			if (opt.getText().trim().equals(choose)) {
//				WaitUtils.javascriptexecutor(driver, opt); // ✅ JS selects the printed value
//				System.out.println("🔥 Biller Selected → " + choose);
//				break;
//			}
//		}
	
	}
	public void datefrom()
	{
		log.info("Clearing the Date Field");
	    driver.findElement(By.xpath("//input[@name='fromDate']")).clear();
	    log.info("Cleared the data field");
	}
	public void search() throws InterruptedException
	{
		log.info("Click on Search Button");
		select= wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[contains(text(),'Search')]")));
		WaitUtils.stabilizeUI(driver);
		WaitUtils.javascriptexecutor(driver, select);
//		WebElement search=driver.findElement(By.xpath("//button[contains(text(),'Search')]"));
//		WaitUtils.stabilizeUI(driver);
//		WaitUtils.javascriptexecutor(driver, search);
		
	
			  
	}
}
