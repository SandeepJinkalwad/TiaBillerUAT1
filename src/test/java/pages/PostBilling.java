package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.BasePage;
import utils.UiStability;
import utils.WaitUtils;

public class PostBilling extends BasePage {
	
	WebDriver driver;
	WebDriverWait wait;
	WebElement select;


	public PostBilling (WebDriver driver) 
	{
		
		this.driver = driver;
		 this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	}
	public void clickpost()
	{
	log.info("Clicking the PostBilling Btn");
	wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("MuiBackdrop-root")));
	WaitUtils.stabilizeUI(driver);
	select=wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(By.xpath("(//button[@type='button'])[3]"))));
	new Actions(driver).moveToElement(select).pause(Duration.ofMillis(100)).click().perform();
   // select=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div//button[@type='button'])[3]")));
    //WaitUtils.javascriptexecutor(driver, select);
    log.info("Clicked the PostBilling Btn");
	}
	
	public void practicename() 
	{
		log.info("Selecting the Practice Name");
	
	
	   select= wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//button[@type='button'])[10]")));
	   UiStability.waitForUiToStabilize(driver,select);
	   select.click();
	
		
			List<WebElement> opts = driver.findElements(By.xpath("//*[@role='option']"));
			
			for (WebElement o : opts) {
				System.out.println(o.getText());
			}
			select=wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(By.xpath("//li[contains(.,'Balance')]"))));
			select.click();
			log.info("Selected the PracticeName");
	}
//		WebElement dropdownBtn = driver.findElement(By.xpath("(//button[@type='button'])[11]"));
//		WaitUtils.javascriptexecutor(driver, dropdownBtn);
//		
//		
//
//		List<WebElement> opts = driver.findElements(By.xpath("//*[@role='option']"));
//		
//		for (WebElement o : opts) {
//			System.out.println(o.getText());
//		}
//		String choose = "Balance Report"; // pick one from printed list
//
//		for (WebElement opt : opts) {
//			if (opt.getText().trim().equals(choose)) {
//				WaitUtils.javascriptexecutor(driver, opt); // ✅ JS selects the printed value
//				System.out.println("🔥 Biller Selected → " + choose);
//				break;
//			}
//}

	
	public void serviceLocation() 
	{
		log.info("Selecting the Service Location");
          wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("MuiBackdrop-root")));
  	      WaitUtils.stabilizeUI(driver);
  	   
		  select=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='hospital']")));
		  new Actions(driver).moveToElement(select).pause(Duration.ofMillis(100)).click().perform();
		  //select.click();
		 
			//WebElement dropdownBtn = driver.findElement(By.xpath("(//button[@type='button'])[10]"));
			//WaitUtils.javascriptexecutor(driver, dropdownBtn);
//			
//			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//		    wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//*[@role='option']")));

			List<WebElement> opts = driver.findElements(By.xpath("//*[@role='option']"));
			
			for (WebElement o : opts) {
				System.out.println(o.getText());
			}
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//li[contains(.,'Growth')]"))).click();
			log.info("Selected the Service Location");
	}
//		WebElement loc=driver.findElement(By.xpath("//input[@name='hospital']"));
//	    WaitUtils.javascriptexecutor(driver, loc);
//		loc.sendKeys("Growth");
//		List<WebElement> opts = driver.findElements(By.xpath("//*[@role='option']"));
//		for (WebElement o : opts) {
//			System.out.println(o.getText());
//
//		}
//
//		String choose = "Growth University RL"; // pick one from printed list
//
//		for (WebElement opt : opts) {
//			if (opt.getText().trim().equals(choose)) {
//				WaitUtils.javascriptexecutor(driver, opt); // ✅ JS selects the printed value
//				System.out.println("🔥 Biller Selected → " + choose);
//				break;
//			}
//		}
		
	
	public void datefrom()
	{
		log.info("Clearing the Date Field");
	 driver.findElement(By.xpath("//input[@name='fromDate']")).clear();
	}
	public void search() throws InterruptedException
	{
		log.info("clicking the search button");
		 select=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[contains(text(),'Search')]")));
		 WaitUtils.stabilizeUI(driver);
		 select.click();
//		WebElement search=driver.findElement(By.xpath("//button[contains(text(),'Search')]"));
//		WaitUtils.javascriptexecutor(driver, search);
		

		
	  
	}
}
