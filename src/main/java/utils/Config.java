package utils;

import java.io.InputStream;
import java.util.Properties;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Config {
	
	private static Properties prop;
	public  WebDriver driver;
	public  Config(WebDriver driver){
		this.driver=driver;
	
	}
    public static Properties load() {
        if (prop == null) {
            try (InputStream is = Config.class.getClassLoader().getResourceAsStream("config.properties")) {
                if (is == null) throw new RuntimeException("config.properties missing");
                prop = new Properties();
                prop.load(is);
            } catch (Exception e) {
                throw new RuntimeException("Failed to load config", e);
            }
        }
        return prop;
    }
    public static void switchToActiveWindow(WebDriver driver) {
        String current = driver.getWindowHandle();
        for (String win : driver.getWindowHandles()) {
            if (!win.equals(current)) {
                driver.switchTo().window(win);
                return;
            }
        }
    }
    public static void selectDropdownByIndex(WebDriver driver,int optionIndex) {
        String xpath = String.format("(//li[@role='option'])[%d]", optionIndex);
        driver.findElement(By.xpath(xpath)).click();
    }
    public static void userinput()
    {
    	Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        System.out.println("Hello " + name + ", you are " + age + " years old");

        sc.close();
    }

}
