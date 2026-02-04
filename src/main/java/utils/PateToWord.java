package utils;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PateToWord 
{

	   private  WebDriver driver;
	    private WebDriverWait wait;
	
	public PateToWord(WebDriver driver)
	{
	    this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	}
	public static void savetoword() throws AWTException, InterruptedException
	{
		Robot robot = new Robot();

		// CTRL + V
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		// CTRL + S
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_S);
		robot.keyRelease(KeyEvent.VK_S);
		robot.keyRelease(KeyEvent.VK_CONTROL);

		Thread.sleep(2000);

		// Type filename
		String fileName = "EmailContent.docx";
		for (char c : fileName.toCharArray()) {
		    robot.keyPress(KeyEvent.getExtendedKeyCodeForChar(c));
		    robot.keyRelease(KeyEvent.getExtendedKeyCodeForChar(c));
		}

		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);

	}
}
