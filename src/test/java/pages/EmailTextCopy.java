
	package pages;

	import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.IOException;
	import java.nio.charset.StandardCharsets;
	import java.nio.file.Files;
	import java.nio.file.Paths;
	import java.time.Duration;

	import org.jsoup.Jsoup;
	import org.jsoup.nodes.Document;
	import org.jsoup.nodes.Element;
	import org.jsoup.nodes.TextNode;

	import org.openqa.selenium.*;
	import org.openqa.selenium.interactions.Actions;
	import org.openqa.selenium.support.ui.ExpectedConditions;
	import org.openqa.selenium.support.ui.WebDriverWait;

	import base.BasePage;
import utils.WaitUtils;

	public class EmailTextCopy extends BasePage {

	    private final WebDriver driver;
	    private final WebDriverWait wait;

	    private final By signinBtn = By.xpath("//div[@class='header__aside']//following::span[3]");
	    private final By emailInput = By.id("identifierId");
	    private final By passwordInput = By.xpath("//input[@type='password']");
	    private final By gmailSearch = By.xpath("//input[@class='gb_ze aJh afOp8c']");
	    private final By emailRow = By.xpath("//tr[@role='row' and contains(@class,'zA')][2]");
	    private final By emailBody = By.xpath("//div[@role='listitem']//div[@dir='ltr']");

	    public EmailTextCopy(WebDriver driver) {
	        this.driver = driver;
	        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	    }

	    /* =========================
	       PUBLIC FLOW
	       ========================= */

	    public void loginAndExtractEmail(String email, String password) throws IOException, AWTException, InterruptedException {
	        switchToLoginWindow();
	        login(email,password);
	        openEmail();
	        copyEmailBodyAsUser();
	        pasteIntoEditorAsUser();
//       String normalizedText = extractAndNormalizeEmail();
//        pasteIntoGoogleSearch(normalizedText);
    
	    }

	    /* =========================
	       LOGIN HELPERS
	       ========================= */

	    private void switchToLoginWindow() {
	        String parent = driver.getWindowHandle();
	        wait.until(ExpectedConditions.elementToBeClickable(signinBtn)).click();
	        wait.until(d -> d.getWindowHandles().size() > 1);

	        for (String win : driver.getWindowHandles()) {
	            if (!win.equals(parent)) {
	                driver.switchTo().window(win);
	                return;
	            }
	            driver.close();
	        }
	     
	    }

	    private void login(String email,String password) {
	        wait.until(ExpectedConditions.visibilityOfElementLocated(emailInput)).sendKeys(email);
	        driver.findElement(By.xpath("//button//span[text()='Next']")).click();
//	     WebElement  select= wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div//a[@aria-label='Try again']")));
//	     WaitUtils.javascriptexecutor(driver, select);
//	        wait.until(ExpectedConditions.visibilityOfElementLocated(emailInput)).sendKeys(email1);
//	       WebElement next= driver.findElement(By.xpath("//button//span[text()='Next']"));
//	       WaitUtils.javascriptexecutor(driver, next);

	        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordInput)).sendKeys(password);
	        driver.findElement(By.xpath("(//button[@type='button'])[2]")).click();
	    }

	    /* =========================
	       EMAIL NAVIGATION
	       ========================= */

	    private void openEmail() {
	    	WebElement select= wait.until(ExpectedConditions.visibilityOfElementLocated(gmailSearch));
		     new Actions(driver).moveToElement(select).pause(Duration.ofMillis(100)).click().perform();
		     select.sendKeys("sandeep",Keys.ENTER);
	        WebElement Select=wait.until(ExpectedConditions.elementToBeClickable(emailRow));
	        WaitUtils.javascriptexecutor(driver, Select);
	        wait.until(ExpectedConditions.visibilityOfElementLocated(emailBody));
	    }

	    /* =========================
	       EXTRACTION & NORMALIZATION
	       ========================= */

	    private String extractAndNormalizeEmail() throws IOException {
	        WebElement body = driver.findElement(emailBody);
	        String html = body.getAttribute("innerHTML");

	        String normalized = normalizeEmailHtml(html);
            System.out.println(normalized);
	        Files.write(
	                Paths.get("email.txt"),
	                normalized.getBytes(StandardCharsets.UTF_8)
	        );

	        return normalized;
	    }

	    /**
	     * Converts email HTML to clean plain text:
	     * - Emojis preserved
	     * - Bullets preserved
	     * - Line-by-line formatting
	     * - NO bold / italic (safe for inputs & search boxes)
	     */
	    private String normalizeEmailHtml(String html) {

	        Document doc = Jsoup.parse(html);

	        // ✅ Preserve <br> as newline
	        doc.select("br").forEach(br ->
	                br.replaceWith(new TextNode("\n"))
	        );

	        // 1️⃣ Emoji recovery
	        doc.select("img").forEach(img -> {
	            String emoji = img.attr("alt");
	            if (emoji == null || emoji.isBlank()) {
	                emoji = img.attr("aria-label");
	            }
	            if (emoji != null && !emoji.isBlank()) {
	                img.replaceWith(new TextNode(emoji));
	            } else {
	                img.remove();
	            }
	        });

	        doc.select("ul > li").forEach(li -> {
	            li.text("• " + li.text());
	        });

	        doc.select("ol").forEach(ol -> {
	            int index = 1;
	            for (Element li : ol.select("> li")) {
	                li.text(index++ + ". " + li.text());
	            }
	        });

	        // 3️⃣ Block → line breaks
	        for (Element el : doc.select("p, div, li")) {
	            el.append("\n");
	         
	        }

	        // ✅ Use wholeText() to preserve formatting
	        return normalizeLines(doc.body().wholeText());
	    }


	    private String normalizeLines(String rawText) {

	        // Normalize line endings
	        rawText = rawText.replace("\r\n", "\n").replace("\r", "\n");

	        StringBuilder out = new StringBuilder();
	        boolean previousEmpty = false;

	        for (String line : rawText.split("\n")) {

	            line = line.replaceAll("[ \\t]+", " ").trim();

	            if (line.isEmpty()) {
	                if (!previousEmpty) {
	                    out.append("\n"); // allow only ONE empty line
	                    previousEmpty = true;
	                }
	                continue;
	            }

	            previousEmpty = false;
	            out.append(line).append("\n");
	        }

	        return out.toString().trim();
	    }

	    /* =========================
	       PASTE TARGET
	       ========================= */

	   
	    private void pasteIntoEditorAsUser() throws AWTException, InterruptedException {

	        driver.switchTo().newWindow(WindowType.TAB);
	        driver.get("https://www.onlinenotepad.io/");

	        WebElement editor = wait.until(
	            ExpectedConditions.elementToBeClickable(
	                By.xpath("//div[@class='ContentEditable__root']")
	            )
	        );

	        editor.click(); // MUST focus editor

	        Robot robot = new Robot();
	        robot.delay(300);

	        robot.keyPress(KeyEvent.VK_CONTROL);
	        robot.keyPress(KeyEvent.VK_V);
	        robot.keyRelease(KeyEvent.VK_V);
	        robot.keyRelease(KeyEvent.VK_CONTROL);
	      //  Thread.sleep(5000);
	       // driver.close();
	    }
	    private void copyEmailBodyAsUser() throws AWTException {

	        WebElement body = wait.until(
	            ExpectedConditions.visibilityOfElementLocated(emailBody)
	        );

	        JavascriptExecutor js = (JavascriptExecutor) driver;
	        js.executeScript("""
	            const range = document.createRange();
	            range.selectNodeContents(arguments[0]);
	            const sel = window.getSelection();
	            sel.removeAllRanges();
	            sel.addRange(range);
	        """, body);

	        Robot robot = new Robot();
	        robot.delay(300);

	        robot.keyPress(KeyEvent.VK_CONTROL);
	        robot.keyPress(KeyEvent.VK_C);
	        robot.keyRelease(KeyEvent.VK_C);
	        robot.keyRelease(KeyEvent.VK_CONTROL);
	    }


	}
/*
  private void pasteIntoGoogleSearch(String text) throws AWTException {

	        driver.switchTo().newWindow(WindowType.TAB);
	    	//driver.get("https://chat.openai.com/");
	    	driver.get("https://www.onlinenotepad.io/");
//    	wait.until(ExpectedConditions.or(
//    	        ExpectedConditions.urlContains("chat.openai.com"),
//    	        ExpectedConditions.urlContains("chatgpt.com")));
//      wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(text(),'Maybe later')]"))).click();
//      wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(text(),'Accept all')]"))).click();
//
//			
//	     WebElement data= wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id='prompt-textarea']")));
	    	// wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@class='create__new__note tooltip']"))).click();
		     WebElement data= wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='ContentEditable__root']")));
		     data.click(); // MUST focus editor

		     Robot robot = new Robot();
		     robot.delay(300);

		     robot.keyPress(KeyEvent.VK_CONTROL);
		     robot.keyPress(KeyEvent.VK_V);
		     robot.keyRelease(KeyEvent.VK_V);
		     robot.keyRelease(KeyEvent.VK_CONTROL);
//            JavascriptExecutor js = (JavascriptExecutor) driver;
//	        js.executeScript("""
//	        	    const el = arguments[0];
//	        	    const text = arguments[1];
//	        	    el.focus();
//	        	    el.innerText = text;
//	        	    el.dispatchEvent(new Event('input', { bubbles: true }));
//	        	""", data, text);
	    }
	    private void copyToClipboard(String text) {
	        Toolkit.getDefaultToolkit()
	               .getSystemClipboard()
	               .setContents(new StringSelection(text), null);
	    }
	    private void pasteUsingClipboard(WebElement element) throws AWTException {
	        element.click();

	        Robot robot = new Robot();
	        robot.delay(300);

	        robot.keyPress(KeyEvent.VK_CONTROL);
	        robot.keyPress(KeyEvent.VK_V);
	        robot.keyRelease(KeyEvent.VK_V);
	        robot.keyRelease(KeyEvent.VK_CONTROL);
	    }
 */

