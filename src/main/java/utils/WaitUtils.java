package utils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;



public class WaitUtils {
	
	   private static final By MUI_BACKDROP =
	            By.className("MuiBackdrop-root");
	   private  WebDriver driver;
	    private WebDriverWait wait;

	    public WaitUtils(WebDriver driver) {
	        this.driver = driver;
	        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	    }

	// ✅ Wait for visibility
    public static void waitForElementVisible(WebDriver driver, WebElement element, int timeout)
    {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfAllElements(element));
    }

    // ✅ Wait for clickability
    public static void waitForElementClickable(WebDriver driver,WebElement element, int timeout)
    {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(element));
    }
    
    public static  void javascriptexecutor(WebDriver driver,WebElement element)
    {
    	
    	JavascriptExecutor js = (JavascriptExecutor) driver;

    	js.executeScript("arguments[0].scrollIntoView(true);", element);
    	  js.executeScript("arguments[0].click();", element);
	
    }
    public static void stabilizeUI(WebDriver driver) 
    {
        JavascriptExecutor js = (JavascriptExecutor) driver;

        try {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(d -> {
                    js.executeScript("""
                        document.querySelectorAll(
                          '.MuiBackdrop-root
                        )
                    """);
                    
                    return true;
                });
        } catch (Exception e) {
            // safe ignore – UI already stable
        }
    }
    public static  void jsClick(WebDriver driver,By locator)
    {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        WebElement element = wait.until(
                ExpectedConditions.presenceOfElementLocated(locator)
        );

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", element);
    }
    
    public static void fluentwait(WebDriver driver,WebElement element)
    {
    	Wait<WebDriver> wait = new FluentWait<>(driver)
    	        .withTimeout(Duration.ofSeconds(100))
    	        .pollingEvery(Duration.ofMillis(200))
    	        .ignoring(StaleElementReferenceException.class);

    	wait.until(ExpectedConditions.elementToBeClickable(element)).click();

    }
    public static void scrollIntoViewSafe(WebDriver driver, By locator) {
        int attempts = 0;

        while (attempts < 2) {
            try {
                WebElement element = new WebDriverWait(driver, Duration.ofSeconds(10))
                        .until(ExpectedConditions.visibilityOfElementLocated(locator));

                ((JavascriptExecutor) driver)
                        .executeScript("arguments[0].scrollIntoView({block:'center'});", element);
                return;

            } catch (StaleElementReferenceException e) {
                attempts++;
            }
        }
        throw new RuntimeException("Element is continuously stale: " + locator);
    }
    
    public static void safeClick(WebDriver driver, By locator ) {
        int attempts = 0;

        while (attempts < 3) {
            try {
                WebElement el = new WebDriverWait(driver, Duration.ofSeconds(10))
                        .until(ExpectedConditions.elementToBeClickable(locator));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", el);
                el.click();
                return;
            } catch (StaleElementReferenceException e) {
                attempts++; // Retry fresh element
            } catch (ElementClickInterceptedException e) {
                // Fallback to JS click
               WebElement el = driver.findElement(locator);
               ((JavascriptExecutor) driver).executeScript("arguments[0].click();", el);                return;
            }
        }

        throw new RuntimeException("❌ safeClick failed after 3 retries for: " + locator);
    }
    
    public static void  waitForReactToFinish(WebDriver driver) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        List<By> loadingIndicators = Arrays.asList(
            By.cssSelector(".MuiBackdrop-root"),            // MUI backdrop
            By.cssSelector(".MuiCircularProgress-root"),    // spinning loader
            By.cssSelector("div[role='progressbar']"),      // common React loader
            By.cssSelector(".loading, .spinner, .progress") // fallback loaders
        );

        for (By locator : loadingIndicators) {
            try {
                wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
            } catch (Exception e) {
                // ignore - element may not exist on this screen
            }
        }
    }
    public static void takeScreenshot(WebDriver driver, String filePath) {
        try {
            Path screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE).toPath();
            Files.copy(screenshot, Path.of(filePath), StandardCopyOption.REPLACE_EXISTING);
            System.out.println("Screenshot saved at: " + filePath);
        } catch (IOException e) {
            System.out.println("Failed to take screenshot: " + e.getMessage());
        }
    }

    // Method to take screenshot of a specific WebElement
    public static void takeElementScreenshot(WebElement element, String filePath) {
        try {
            Path screenshot = element.getScreenshotAs(OutputType.FILE).toPath();
            Files.copy(screenshot, Path.of(filePath), StandardCopyOption.REPLACE_EXISTING);
            System.out.println("Element screenshot saved at: " + filePath);
        } catch (IOException e) {
            System.out.println("Failed to take element screenshot: " + e.getMessage());
        }
    }
    public static void waitForBackdropToDisappear(WebDriver driver) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(
            By.cssSelector(".MuiBackdrop-root")
        ));
    }
    
//    public static void safeclickbtn(By locator)
//    {
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
//
//        // wait for backdrop to disappear
//        try {
//            wait.until(ExpectedConditions.invisibilityOfElementLocated(
//                    By.cssSelector(".MuiBackdrop-root")));
//        } catch (TimeoutException e) {
//            // ignore
//        }
//
//        WebElement element = wait.until(
//                ExpectedConditions.refreshed(
//                        ExpectedConditions.elementToBeClickable(locator)
//                )
//        );
//
//        element.click();
//
//    }
//    public static void stableClick(WebDriver driver, By locator) {
//
//        // 1. Ensure page loaded
//        new WebDriverWait(driver, Duration.ofSeconds(15))
//            .until(d -> ((JavascriptExecutor)d)
//                .executeScript("return document.readyState")
//                .equals("complete"));
//
//        // 2. Kill any overlay (critical)
//        JSUtils.forceRemoveBlockingUI(driver);
//
//        // 3. Locate fresh element
//        WebElement el = new WebDriverWait(driver, Duration.ofSeconds(10))
//            .until(d -> d.findElement(locator));
//
//        // 4. Scroll + JS click
//        JSUtils.scrollCenter(driver, el);
//        JSUtils.jsClick(driver, el);
//    }
//    public class JSUtils {
//
//        public static void forceRemoveBlockingUI(WebDriver driver) {
//            ((JavascriptExecutor) driver).executeScript("""
//                document.querySelectorAll(
//                  '.MuiBackdrop-root, div[role="presentation"]'
//                ).forEach(e => e.remove());
//            """);
//        }
//
//        public static void scrollCenter(WebDriver driver, WebElement el) {
//            ((JavascriptExecutor) driver)
//                .executeScript("arguments[0].scrollIntoView({block:'center'});", el);
//        }
//
//        public static void jsClick(WebDriver driver, WebElement el) {
//            ((JavascriptExecutor) driver)
//                .executeScript("arguments[0].click();", el);
//        }
//    }
//   
//    public static void waitForUrlChange(
//            WebDriver driver, String oldUrl) {
//
//        new WebDriverWait(driver, Duration.ofSeconds(10))
//            .until(d -> !d.getCurrentUrl().equals(oldUrl));
//    }

    public   void waitForIframeToStopBlocking(By iframeLocator) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        wait.until(driver -> {
            List<WebElement> iframes = driver.findElements(iframeLocator);

            if (iframes.isEmpty()) return true;

            WebElement iframe = iframes.get(0);

            // iframe exists but no longer blocks UI
            return !iframe.isDisplayed()
                   || iframe.getCssValue("pointer-events").equals("none")
                   || iframe.getSize().getHeight() == 0;
        });
    }
}
