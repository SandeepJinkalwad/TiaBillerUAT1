package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import base.BasePage;
import utils.Config;
import utils.UiStability;
import utils.WaitUtils;

public class CreateClaim extends BasePage{

	public WebDriver driver;
    WebElement select;
	WebDriverWait wait;
	public CreateClaim(WebDriver driver) 
	{
		
		this.driver = driver;
		 this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	}
	
	public void clickclaim() throws InterruptedException 
			{
		log.info("Selecting the Create Claim Button");
	
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("MuiBackdrop-root")));
		WaitUtils.stabilizeUI(driver);
		select=wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(By.xpath("(//div//button[@type='button'])[1]"))));
		 UiStability.waitForUiToStabilize(driver, select);
		new Actions(driver).moveToElement(select).pause(Duration.ofMillis(100)).click().perform();
	//	select=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div//button[@type='button'])[1]")));
	   // UiStability.waitForUiToStabilize(driver, select);
		//select.click();
		Thread.sleep(1000);
		log.info("Selected Create Claim");
			}
//	    wait.until(ExpectedConditions.invisibilityOfElementLocated(loader));
//	    wait.until(ExpectedConditions.visibilityOfElementLocated(createClaimLink)).click();
//			
//			}
	public void practicename() 
	{
		log.info("Selecting the Practice Name");
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("MuiBackdrop-root")));
		WaitUtils.stabilizeUI(driver);

		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(By.xpath("(//button[@class='MuiButtonBase-root MuiIconButton-root MuiIconButton-sizeMedium MuiAutocomplete-popupIndicator css-15ep634'])[1]")))).click();
		
		//UiStability.waitForUiToStabilize(driver, select);
			//	select.click();
		

			List<WebElement> opts = driver.findElements(By.xpath("//*[@role='option']"));
			
			for (WebElement o : opts) {
				System.out.println(o.getText());
			}
			
			select=wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(By.xpath("//li[contains(.,'Balance')]"))));

			select.click();
			log.info("Selected the Practice Name");
			}

	public void serviceLocation() 
	{
		log.info("Selecting the Service Location");
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='hospitalName']"))).sendKeys("Growth");
		List<WebElement> opts = driver.findElements(By.xpath("//*[@role='option']"));
		for (WebElement o : opts) {
			System.out.println(o.getText());

		}
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//li[contains(.,'Growth')]"))).click();
		log.info("Selected the service Location");
		
//		String choose = "Growth University RL"; // pick one from printed list
//
//		for (WebElement opt : opts) {
//			if (opt.getText().trim().equals(choose)) {
//				WaitUtils.javascriptexecutor(driver, opt); // ✅ JS selects the printed value
//				System.out.println("🔥 Biller Selected → " + choose);
//				break;
//			}
//		}

	}

	public void patientname()
	{
		log.info("Selecting the Patient Name");
	    select=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='patientName']")));
		//WebElement patient=driver.findElement(By.xpath("//input[@name='patientName']"));
	    WaitUtils.stabilizeUI(driver);
		select.sendKeys("Dhorey");
		//WaitUtils.javascriptexecutor(driver,select);

		List<WebElement> opts = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//*[@role='option']")));
		
		for (WebElement o : opts) {
				  WaitUtils.javascriptexecutor(driver, o); // ✅ JS selects the printed value
					System.out.println("" + o);
					break;			
		}
		log.info("Selected the Patient Name");
		
		
	
//		  String choose = "Mahajan Hemant ";
//
//		  for (WebElement opt : driver.findElements(By.xpath("//*[@role='option']"))) {
//			  if (opt.getText().trim().equals(choose)) {
//				  WaitUtils.javascriptexecutor(driver, opt); // ✅ JS selects the printed value
//					System.out.println("🔥 JS Selected → " + choose);
//					break;
//				}
//		  }
	}
	

	public void doctorname() 
	{
		
			select = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='doctorName']")));
			select.sendKeys("Jay");
		//driver.findElement(By.xpath("//input[@name='doctorName']")).sendKeys("jay");
		List<WebElement> opts = driver.findElements(By.xpath("//*[@role='option']"));
		for (WebElement o : opts) {
			System.out.println(o.getText());
		}
		select= wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//li[contains(.,'jay')]")));
		WaitUtils.stabilizeUI(driver);
		select.click();
		}
		
	
		
//		String choose = "jay"; // pick one from printed list
//
//		for (WebElement opt : opts) {
//			if (opt.getText().trim().equals(choose)) {
//				WaitUtils.javascriptexecutor(driver, opt);// ✅ JS selects the printed value
//				System.out.println("🔥 Biller Selected → " + choose);
//				break;
//			}
//		}} catch (Exception e) {
//		    System.out.println("Element not found: " + e.getMessage());
//		}
	
	

public void datefrom()
{
	log.info("Clearing the Date Field");
 driver.findElement(By.xpath("//input[@name='fromDate']")).clear();
 log.info("Cleared the Date Field");
}
public void search()
{
	log.info("Clicking the Search button ");
	WaitUtils.stabilizeUI(driver);
	wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[contains(text(),'Search')]"))).click();
	log.info("Clicked the Search button");
	//WebElement search=driver.findElement(By.xpath("//button[contains(text(),'Search')]"));
	// WaitUtils.waitForElementVisible(driver,search, 100);
//	WaitUtils.javascriptexecutor(driver, select);
	
  
}
public void viewall() 
{
	log.info("Clicking on View All button");
	select= wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[contains(text(),'All')]")));
	WaitUtils.stabilizeUI(driver);
//WebElement dropdownBtn = driver.findElement(By.xpath("//button[contains(text(),'All')]"));
WaitUtils.javascriptexecutor(driver, select);
//WaitUtils.waitForElementVisible(driver, select, 100);
log.info("Clicked on vie button");
}

public void addclaim() throws InterruptedException
{
	log.info("Clicking on add Claim Button");
	//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	// Hover to open the dropdown
	WebElement parent = wait.until(ExpectedConditions.visibilityOfElementLocated(
	        By.xpath("//div[@class='MuiPaper-root MuiPaper-elevation MuiPaper-rounded MuiPaper-elevation3 css-vuzb25']")));

	Actions actions = new Actions(driver);
	actions.moveToElement(parent).perform();

	// Wait for MUI popper to appear
	wait.until(ExpectedConditions.visibilityOfElementLocated(
	        By.xpath("//ul//li//button[contains(text(),'Add Claim')]")));

	// Locate the button
	WebElement childButton = driver.findElement(
	        By.xpath("//button[contains(text(),'Add Claim')]"));
                     
	// JS Click – most reliable for MUI
	
	WaitUtils.javascriptexecutor(driver, childButton);
	log.info("Clicked On Add Claim Button");
	}

public void EditBasicDetails() throws InterruptedException
{
	log.info("Clicking Edit Button");
	   By editButtonLocator = By.xpath("//*[contains(text(),'Edit')]");
	  //  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	    
	    int attempts = 0;
	    while (attempts < 3) {
	        try {
	            // Wait until element is visible and clickable
	            WebElement editButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[contains(text(),'Edit')]")));
	            
	            // Scroll into view
	            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", editButton);
	            Thread.sleep(3000); // small pause
	            
	            try {
	                // Try normal click first
	               WaitUtils.jsClick(driver, editButtonLocator);
	            } catch (Exception e) {
	                // If normal click fails, use JS click
	                WaitUtils.javascriptexecutor(driver, editButton);
	            }
	            
	            System.out.println("Biller Clikced Edit button");
	            break; // exit loop if successful
	        } catch (Exception e) {
	            System.out.println("Attempt " + (attempts + 1) + " failed. Retrying...");
	            attempts++;
	            try { Thread.sleep(500); } catch (InterruptedException ie) { }
	        }
	    }
	    
	    if (attempts == 3) {
	        throw new RuntimeException("Failed to click Edit button after 3 attempts.");
	    }
	  
	    log.info("Clicked Edit Button ");
	    Thread.sleep(3000);
}




public void priadd() throws InterruptedException
{
	log.info("Clicking on Primary Address");
	select=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(text(),'Primary Address')]")));
	WaitUtils.javascriptexecutor(driver, select);
	Thread.sleep(3000);
	log.info("Clicked on Primary Address");
}
public void Insurance() throws InterruptedException
{
	log.info("Clicking on Insurance tab");
	select= wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//button[contains(text(),'Insurance')])[1]")));
	WaitUtils.stabilizeUI(driver);
	//WebElement ins=driver.findElement(By.xpath("(//button[contains(text(),'Insurance')])[1]"));
	WaitUtils.javascriptexecutor(driver, select);
	log.info("Clicked on Insurance Tab");
	log.info("Clicking on Subscriber Details");
	select= wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[contains(text(),'Subscriber Details')]")));
	WaitUtils.stabilizeUI(driver);
	//WebElement SBdetails=driver.findElement(By.xpath("//button[contains(text(),'Subscriber Details')]"));
	WaitUtils.javascriptexecutor(driver, select);
	log.info("Clicked on Subscriber Details");
	log.info("Clicking on Subscriber Address");
	select= wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[contains(text(),'Subscriber Address')]")));
	WaitUtils.stabilizeUI(driver);
	//WebElement SBAdd=driver.findElement(By.xpath("//button[contains(text(),'Subscriber Address')]"));
	WaitUtils.javascriptexecutor(driver, select);
	log.info("Clicked on Subscriber Address");
}

//public void Gurdetails()
//{
//	By add=By.xpath("//*[contains(text(),'Guarantor Details')]");
//	WaitUtils.safeClick(driver,add );
//}
public void savedetail()
{
	log.info("Clicking on Save Button");
	By add=By.xpath("//*[contains(text(),'Save')]");
	WaitUtils.safeClick(driver,add );
	log.info("Clicked on Save Button");
}

public void reimbursement() throws InterruptedException
{
	log.info("Clicking on Reimbursement Tab");
	By ins = By.xpath("//*[contains(text(),'Reimbursement')]");
	   
	    
	    int attempts = 0;
	    while (attempts < 4) {
	        try {
	            // Wait until element is visible and clickable
	            WebElement reimb = wait.until(ExpectedConditions.elementToBeClickable(ins));
	            
	            // Scroll into view
	            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", reimb);
	            Thread.sleep(3000); // small pause
	            
	            try {
	                // Try normal click first
	               WaitUtils.safeClick(driver, ins);
	            } catch (Exception e) {
	                // If normal click fails, use JS click
	                WaitUtils.javascriptexecutor(driver, reimb);
	            }
	            
	           // System.out.println("Biller Clicked Reimbursement button .");
	            break; // exit loop if successful
	        } catch (Exception e) {
	            System.out.println("Attempt " + (attempts + 1) + " failed. Retrying...");
	            attempts++;
	            try { Thread.sleep(500); } catch (InterruptedException ie) { }
	        }
	    }
	    
	    if (attempts == 3) {
	        throw new RuntimeException("Failed to click Reimbursement button after 3 attempts.");
	    }
	    Thread.sleep(3000);
	
	    log.info("Clicked on Reimbursement Tab");
}

public void primins()
{
	log.info("Clicking on Primary Insurance Tab");
	WebElement insurance=driver.findElement(By.xpath("//input[@class='PrivateSwitchBase-input css-1m9pwf3']"));
	WaitUtils.javascriptexecutor(driver, insurance);
	log.info("Clicked on Primary Insurance Tab");
}
public void chargecapture()  {
	log.info("Clicking on Charge Capture Tab");
	WebElement cap = driver.findElement(By.xpath("//*[contains(text(),'Charge Capture')]"));
    WaitUtils.javascriptexecutor(driver, cap);
    log.info("Clicked on Charge Capture Tab");
}
public void LOS1()
{
	log.info("Adding Details in LOS1 ");
	
	Actions act = new Actions(driver);
//	WebElement ps=driver.findElement(By.xpath("(//div[contains(@class,'MuiInputBase-root')]//input[@class='MuiSelect-nativeInput css-1k3x8v3'])[2]"));
//	   ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);",ps);
//	WaitUtils.javascriptexecutor(driver, ps);
	
	WebElement pos = driver.findElement(By.xpath("(//div[@id='mui-component-select-placeOfService'])[1]"));
	WaitUtils.stabilizeUI(driver);
	pos.click();
	Config.selectDropdownByIndex(driver,4); 
	act.sendKeys(Keys.ESCAPE).perform();
	
	WebElement pro = driver.findElement(By.xpath("(//div//button[@type='button'])[23]"));
	WaitUtils.stabilizeUI(driver);
	WaitUtils.javascriptexecutor(driver, pro);
	//pro.click();
	
	select = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//button[contains(text(),'93000')])[1]")));
	WaitUtils.stabilizeUI(driver);
	WaitUtils.javascriptexecutor(driver, select);

	act.sendKeys(Keys.ESCAPE).perform();
	
	WebElement addcharge = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//input[@name='unitCharge'])[1]")));
	WaitUtils.stabilizeUI(driver);
	addcharge.sendKeys("120");
	log.info("Added details in LOS1");
	}
public void LOS2()
{
	log.info("Adding Details in LOS2");
	Actions act = new Actions(driver);
	WebElement pos1 = driver.findElement(By.xpath("(//div[@id='mui-component-select-placeOfService'])[2]"));
    pos1.click();
	Config.selectDropdownByIndex(driver,5); 
	act.sendKeys(Keys.ESCAPE).perform();
	
	WebElement pro1 = driver.findElement(By.xpath("(//div//button[@type='button'])[26]"));
	WaitUtils.stabilizeUI(driver);
	WaitUtils.javascriptexecutor(driver, pro1);
	//pro.click();
	
	
	WebElement textbox = driver.findElement(By.xpath("//div[@class='MuiInputBase-root MuiOutlinedInput-root MuiInputBase-colorPrimary MuiInputBase-formControl MuiInputBase-sizeSmall css-1bc3wrf']/following::input[75]"));
	//WebElement textbox = driver.findElement(By.xpath("(//div//input[@type='text'])[52]"));
  WaitUtils.stabilizeUI(driver);  
   WaitUtils.javascriptexecutor(driver, textbox);
	//textbox.click();
	textbox.sendKeys("8");
	
	WebElement search= driver.findElement(By.xpath("(//button[@type='button'])[41]"));
	WaitUtils.stabilizeUI(driver);
	WaitUtils.javascriptexecutor(driver, search);
	
	//WaitUtils.stabilizeUI(driver);
	select=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//td[@class='MuiTableCell-root MuiTableCell-body MuiTableCell-sizeMedium css-yz5mi3']/following::button[20])[2]")));
	//WaitUtils.stabilizeUI(driver);
	UiStability.waitForUiToStabilize(driver, select);
	//WaitUtils.javascriptexecutor(driver, select);

	act.sendKeys(Keys.ESCAPE).perform();
	
	WebElement addcharge1 = driver.findElement(By.xpath("(//input[@name='unitCharge'])[2]"));
	WaitUtils.stabilizeUI(driver);
	addcharge1.sendKeys("110");
	log.info("Added details in LOS2");
}
public void LOS3()
{
	log.info("Adding Details in LOS3");
	Actions act = new Actions(driver);
	WebElement pos1 = driver.findElement(By.xpath("(//div[@id='mui-component-select-placeOfService'])[3]"));
    pos1.click();
	Config.selectDropdownByIndex(driver,5); 
	act.sendKeys(Keys.ESCAPE).perform();
	
	WebElement pro1 = driver.findElement(By.xpath("(//div//button[@type='button'])[29]"));
	WaitUtils.javascriptexecutor(driver, pro1);
	//pro.click();
	
	WebElement textbox = driver.findElement(By.xpath("(//div//input[@type='text'])[52]"));
	textbox.click();
	textbox.sendKeys("8");
	WebElement search= driver.findElement(By.xpath("(//button[@type='button'])[41]"));
	WaitUtils.javascriptexecutor(driver, search);
	select=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//button[contains(text(),'80307')])[1]")));
	WaitUtils.stabilizeUI(driver);
	WaitUtils.javascriptexecutor(driver, select);

	act.sendKeys(Keys.ESCAPE).perform();
	
	WebElement addcharge1 = driver.findElement(By.xpath("(//input[@name='unitCharge'])[3]"));
	addcharge1.sendKeys("110");
	log.info("Added details in LOS3");
}

public void LOS4()
{
	log.info("Adding Details in LOS4 ");

	Actions act = new Actions(driver);
	WebElement pos1 = driver.findElement(By.xpath("(//div[@id='mui-component-select-placeOfService'])[4]"));
    pos1.click();
	Config.selectDropdownByIndex(driver,5); 
	act.sendKeys(Keys.ESCAPE).perform();
	
	WebElement pro1 = driver.findElement(By.xpath("(//div//button[@type='button'])[32]"));
	WaitUtils.javascriptexecutor(driver, pro1);
	//pro.click();
	
	WebElement textbox = driver.findElement(By.xpath("(//div//input[@type='text'])[52]"));
	textbox.click();
	textbox.sendKeys("8");
	WebElement search= driver.findElement(By.xpath("(//button[@type='button'])[41]"));
	WaitUtils.javascriptexecutor(driver, search);
	 select=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//button[contains(text(),'80307')])[1]")));
	WaitUtils.javascriptexecutor(driver, select);

	act.sendKeys(Keys.ESCAPE).perform();
	
	WebElement addcharge1 = driver.findElement(By.xpath("(//input[@name='unitCharge'])[4]"));
	addcharge1.sendKeys("110");
	log.info("Added Details in LOS4 ");
}

public void LOS5()
{
	log.info("Adding Details in LOS5 ");
	Actions act = new Actions(driver);
	WebElement pos1 = driver.findElement(By.xpath("(//div[@id='mui-component-select-placeOfService'])[5]"));
    pos1.click();
	Config.selectDropdownByIndex(driver,5); 
	act.sendKeys(Keys.ESCAPE).perform();
	
	WebElement pro1 = driver.findElement(By.xpath("(//div//button[@type='button'])[35]"));
	WaitUtils.javascriptexecutor(driver, pro1);
	//pro.click();
	
//	WebElement textbox = driver.findElement(By.xpath("(//div//input[@type='text'])[52]"));
//	textbox.click();
//	textbox.sendKeys("8");
//	WebElement search= driver.findElement(By.xpath("(//button[@type='button'])[41]"));
//	WaitUtils.javascriptexecutor(driver, search);
    select=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//button[contains(text(),'84600')])[1]")));
	WaitUtils.javascriptexecutor(driver, select);

	act.sendKeys(Keys.ESCAPE).perform();
	
	WebElement addcharge1 = driver.findElement(By.xpath("(//input[@name='unitCharge'])[5]"));
	addcharge1.sendKeys("110");
	log.info("Added Details in LOS5 ");
}

public void selectaction()
{
	log.info("Selecting an Action ");
WebElement dropdownBtn = driver.findElement(By.xpath("(//div[@class='MuiInputBase-root MuiOutlinedInput-root MuiInputBase-colorPrimary MuiInputBase-formControl MuiInputBase-sizeSmall css-1vtw7ve'])[7]"));
dropdownBtn.click();	
//WaitUtils.javascriptexecutor(driver, dropdownBtn);
//
List<WebElement> opts = driver.findElements(By.xpath("//*[@role='option']"));
for (WebElement o : opts) {
	System.out.println(o.getText());
}
String choose = "E-submit to primary"; // pick one from printed list

for (WebElement opt : opts) {
	if (opt.getText().trim().equals(choose)) {
		WaitUtils.javascriptexecutor(driver, opt); // ✅ JS selects the printed value
		System.out.println("🔥 Biller Selected → " + choose);
		break;
	}
}
log.info("Selected an Action");
}
public void save() throws InterruptedException
{
	log.info("Clicking On Save Button ");
   WebElement savebtn = driver.findElement(By.xpath("//button[contains(text(),'Save')]"));
   WaitUtils.javascriptexecutor(driver, savebtn);
   log.info("Clicked on Save Button");
   log.info("Clicking Yes Button ");
   wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[contains(text(),'Yes')]"))).click();
 log.info("Clicked Yes Button");
 


}

}


