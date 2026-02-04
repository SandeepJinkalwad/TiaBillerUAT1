package pages;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utils.UiStability;
import utils.WaitUtils;

public class Collection 
{

	public WebDriver driver;
    WebElement select;
	WebDriverWait wait;
	
	public Collection(WebDriver driver) 
	{
		this.driver = driver;
		 this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	}
	
	
	public void clickcollection() throws InterruptedException 
	{
		 wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".MuiBackdrop-root") ));
		 wait.until(driver ->
	        ((JavascriptExecutor) driver).executeScript("return document.querySelectorAll('.MuiBackdrop-root').length === 0").equals(true));
		 UiStability.waitForUiToStabilize(driver, null);
wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@aria-label='Collections']"))).click();
 
//new Actions(driver).moveToElement(select).pause(Duration.ofMillis(100)).click().perform();
//	select=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div//button[@type='button'])[1]")));
// UiStability.waitForUiToStabilize(driver, select);
//select.click();

	}
	public void addnew()
	{
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".MuiBackdrop-root")));
		wait.until(driver ->
		((JavascriptExecutor) driver).executeScript("return document.querySelectorAll('.MuiBackdrop-root').length === 0").equals(true));
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'Add New')]"))).click();
	}
	public void addpayment()
	{
		
		WebElement dropdownBtn = driver.findElement(By.xpath("(//input[@placeholder='Select Payor Type'])[1]"));
		dropdownBtn.click();	
	
		List<WebElement> opts = driver.findElements(By.xpath("//*[@role='option']"));
		for (WebElement o : opts) {
		System.out.println(o.getText());
		}
	
		String choose = "Insurance"; // pick one from printed list

		for (WebElement opt : opts) {
		if (opt.getText().trim().equals(choose)) {
		WaitUtils.javascriptexecutor(driver, opt); // ✅ JS selects the printed value
		System.out.println("🔥 Biller Selected → " + choose);
		break;
		}
		}
	
		}
	public void selectpayor(String Payor)
	{
	    // 2️⃣ Wait for input
	    By input = By.xpath("//input[@placeholder='Select Payor']");
	    WebElement payorInput = wait.until(
	            ExpectedConditions.visibilityOfElementLocated(input)
	    );
          payorInput.click();
	    // 3️⃣ Type
	    payorInput.sendKeys(Payor);

	    // 4️⃣ Select option (portal-based)
	    By option = By.xpath("//li[@role='option' and contains(text(),'" + Payor + "')]");
	    wait.until(ExpectedConditions.elementToBeClickable(option)).click();
	}
	        
	
	//"C:\Users\Dell\OneDrive - Avotech systems pvt ltd (1)\Desktop\EDI835\28-11-2025\979397106251128060503.CLP"
	public void upload() throws AWTException
	{
		
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@aria-label='Upload']"))).click();
		StringSelection filePath = new StringSelection("C:\\Users\\Dell\\OneDrive - Avotech systems pvt ltd (1)\\Desktop\\EDI835\\28-11-2025\\979397106251128060503.CLP");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(filePath, null);

		Robot robot = new Robot();
		robot.delay(1000);

		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);

		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);
		
	}
	
}
