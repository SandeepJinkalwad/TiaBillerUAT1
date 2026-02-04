
package pages;

import base.BasePage;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.TextNode;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.Duration;

public class EmailLogin extends BasePage {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final JavascriptExecutor js;
    private final Actions actions;

    private final By signInBtn = By.xpath("//div[@class='header__aside']//following::span[3]");
    private final By emailInput = By.id("identifierId");
    private final By passwordInput = By.xpath("//input[@type='password']");

    public EmailLogin(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        this.js = (JavascriptExecutor) driver;
        this.actions = new Actions(driver);
    }

    public void loginAndPasteMailToChatGPT(String emailId, String password) throws IOException {

        String parentWindow = driver.getWindowHandle();
        wait.until(ExpectedConditions.elementToBeClickable(signInBtn)).click();
        wait.until(d -> d.getWindowHandles().size() > 1);

        switchToNewWindow(parentWindow);

        wait.until(ExpectedConditions.visibilityOfElementLocated(emailInput)).sendKeys(emailId);
        click(By.xpath("//div[@class='VfPpkd-dgl2Hf-ppHlrf-sM5MNb']//following::button[1]"));

        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordInput)).sendKeys(password);
        click(By.xpath("(//button[@type='button'])[2]"));

        openInboxAndSelectMail();

        WebElement mailBody = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[@role='listitem']//div[@dir='ltr']")
        ));

        String normalizedText = normalizeForChatGPT(mailBody.getAttribute("innerHTML"));
        Files.write(Paths.get("email.txt"), normalizedText.getBytes(StandardCharsets.UTF_8));

        openChatGPTAndPaste(normalizedText);
    }

    /* ===================== Browser Actions ===================== */

    private void switchToNewWindow(String parent) {
        for (String win : driver.getWindowHandles()) {
            if (!win.equals(parent)) {
                driver.switchTo().window(win);
                return;
            }
        }
    }

    private void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    private void openInboxAndSelectMail() {

        WebElement menu=wait.until(ExpectedConditions.elementToBeClickable((By.xpath("//div[@aria-label='Main menu']"))));
        actions.moveToElement(menu).click().perform();
        click(By.xpath("//div[@class='TN bzz aHS-bnt']"));

        WebElement search = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//input[contains(@class,'gb_ze')]")
        ));
        search.sendKeys("Hemant", Keys.ENTER);

        WebElement mailRow = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//tr[contains(@class,'zA')][2]")
        ));
        actions.moveToElement(mailRow).click().perform();
    }

    private void openChatGPTAndPaste(String text) {

        driver.switchTo().newWindow(WindowType.TAB);
        driver.get("https://chat.openai.com/");

        wait.until(ExpectedConditions.or(
                ExpectedConditions.urlContains("chat.openai.com"),
                ExpectedConditions.urlContains("chatgpt.com")
        ));

        dismissPopupIfPresent("Maybe later");
        dismissPopupIfPresent("Accept all");
        
        js.executeScript("""
                navigator.clipboard.writeText(arguments[0]);
            """, text);

        WebElement prompt = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("prompt-textarea")
        ));
        prompt.click();
        new Actions(driver)
        .keyDown(Keys.CONTROL)
        .sendKeys("v")
        .keyUp(Keys.CONTROL)
        .perform();
//        js.executeScript("""
//                arguments[0].focus();
//                document.execCommand('selectAll', false, null);
//                document.execCommand('insertText', false, arguments[1]);
//            """, prompt, text);
    }

    private void dismissPopupIfPresent(String text) {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//div[contains(text(),'" + text + "')]")
            )).click();
        } catch (TimeoutException ignored) {}
    }

    /* ===================== HTML → TEXT NORMALIZER ===================== */

    private String normalizeForChatGPT(String html) {

    	Document doc = Jsoup.parse(html);

        /* 1️⃣ Remove garbled / decorative unicode text */
        doc.select("*").forEach(el -> {
            String clean = el.text()
                    .replaceAll("[\\p{InMathematicalAlphanumericSymbols}]", "")
                    .replaceAll("[^\\x00-\\x7F•✅→/&()\\-]", "");
            el.text(clean);
        });

        /* 2️⃣ Convert emoji images → unicode */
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

        /* 3️⃣ Normalize list items */
        doc.select("li").forEach(li -> li.prependText("• "));

        /* 4️⃣ Block elements → line breaks */
        for (Element el : doc.select("p, div, li")) {
            el.after("\n");
            el.unwrap();
        }

        /* 5️⃣ Strip all remaining tags */
        String raw = doc.body().html()
                .replaceAll("(?i)<br\\s*/?>", "\n")
                .replaceAll("<[^>]+>", "")
                .replace("&nbsp;", " ")
                .replace("&amp;", "&");

        StringBuilder out = new StringBuilder();

        for (String line : raw.split("\\n")) {

            line = line.trim();

            /* Remove empty or junk bullets */
            if (line.isEmpty() || line.equals("•")) continue;

            /* Prevent bullet duplication */
            if (line.startsWith("• •")) {
                line = line.replaceFirst("•\\s+", "");
            }

            out.append(line).append("\n");
        }

        return out.toString().trim();
    }
//    private String toUnicodeBold(String input) {
//        StringBuilder sb = new StringBuilder();
//        for (char c : input.toCharArray()) {
//            if (c >= 'A' && c <= 'Z') sb.append((char) (c - 'A' + 0x1D400));
//            else if (c >= 'a' && c <= 'z') sb.append((char) (c - 'a' + 0x1D41A));
//            else if (c >= '0' && c <= '9') sb.append((char) (c - '0' + 0x1D7CE));
//            else sb.append(c);
//        }
//        return sb.toString();
//    }
}











//package pages;
//
//
//import java.io.IOException;
//import java.nio.charset.StandardCharsets;
//import java.nio.file.Files;
//import java.nio.file.Paths;
//import java.time.Duration;
//
//import org.jsoup.Jsoup;
//import org.jsoup.nodes.Document;
//import org.jsoup.nodes.Element;
//import org.jsoup.nodes.TextNode;
//import org.jsoup.safety.Safelist;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.JavascriptExecutor;
//import org.openqa.selenium.Keys;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.WindowType;
//import org.openqa.selenium.interactions.Actions;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//import base.BasePage;
//
//
//public class EmailLogin extends BasePage
//{
//	WebDriver driver;
//	WebDriverWait wait;
//	WebElement select;
//	By signin = By.xpath("//div[@class='header__aside']//following::span[3]");
//	By email = By.xpath("//input[@id='identifierId']");
//	By password = By.xpath("//input[@type='password']");
//    //By firstname = By.xpath("//input[@id='firstName']");
//  
//    public EmailLogin(WebDriver driver) 
//    {
//        this.driver = driver;             
//        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
//    }  
//	public void clicksignin1(String emailid, String pass) throws IOException 
//	{
//		String parent = driver.getWindowHandle();
//	      wait.until(ExpectedConditions.elementToBeClickable(signin)).click();
//	      wait.until(driver -> driver.getWindowHandles().size() > 1);
//
//	      for (String win : driver.getWindowHandles()) 
//	      {
//	          if (!win.equals(parent)) {
//	              driver.switchTo().window(win);
//	              break;
//	          }
//	          driver.close();
//	      }
//	      wait.until(ExpectedConditions.presenceOfElementLocated(email)).sendKeys(emailid);
//	      wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='VfPpkd-dgl2Hf-ppHlrf-sM5MNb']//following::button[1]"))).click();  
//	 
//	        wait.until(ExpectedConditions.visibilityOfElementLocated(password)).sendKeys(pass);
//	        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[@type='button'])[2]"))).click();
//	  
//	      select=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@aria-label='Main menu']")));
//	      new Actions(driver).moveToElement(select).pause(Duration.ofMillis(100)).click().perform();
//	      select=  wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='TN bzz aHS-bnt']")));
//	      new Actions(driver).moveToElement(select).pause(Duration.ofMillis(100)).click().perform();
//	     select= wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@class='gb_ze aJh afOp8c']")));
//	     new Actions(driver).moveToElement(select).pause(Duration.ofMillis(100)).click().perform();
//	     select.sendKeys("Hemant",Keys.ENTER);
//	     
//	    select =wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//tr[@role='row' and contains(@class,'zA')][2]")));
//	    new Actions(driver).moveToElement(select).pause(Duration.ofMillis(100)).click().perform();
//
//	    	      select = wait.until(
//	    	    		    ExpectedConditions.refreshed(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@role='listitem']//div[@dir='ltr']"))));
//
//	    	    		JavascriptExecutor js = (JavascriptExecutor) driver;
//
//	    	    	
////	    	    		String text = (String) js.executeScript(
////	    	    		    "return arguments[0].textContent;", select
////	    	    		);
//
//	    	    		String html = select.getAttribute("innerHTML");
//	    	    		String finalHtml = normalizeForChatGPT(html);
//	    	    		//String finalHtml  = boldOnlyHeadings(normalized);
//	    	    
//	    	    		System.out.println("Email content:\n" + finalHtml);
//
//	    	    		Files.write(
//	    	    		    Paths.get("email.html"),
//	    	    		    finalHtml.getBytes(StandardCharsets.UTF_8)
//	    	    		);
//	    	    		// Print correct content
////	    	    		System.out.println("Email content:\n" + text);
////
////	    	    		// Write to file
////	    	    		Files.write(
////	    	    		    Paths.get("email.txt"),
////	    	    		    text.getBytes(StandardCharsets.UTF_8)
////	    	    		);
//	    	driver.switchTo().newWindow(WindowType.TAB);
////	    	driver.get("https://www.google.com/");
//	    	
//	    
//	    	
////	    	WebElement data= wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//textarea[@id='APjFqb']")));
////		     data.click();
////		     js.executeScript("""
////		    		    const textarea = arguments[0];
////		    		    textarea.focus();
////		    		    textarea.value = arguments[1];
////		    		    textarea.dispatchEvent(new Event('input', { bubbles: true }));
////		    		""", data, finalHtml);
//	    	driver.get("https://chat.openai.com/");
//	    	wait.until(ExpectedConditions.or(
//	    	        ExpectedConditions.urlContains("chat.openai.com"),
//	    	        ExpectedConditions.urlContains("chatgpt.com")));
//	      wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(text(),'Maybe later')]"))).click();
//	      wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(text(),'Accept all')]"))).click();
//
//	  	js.executeScript("""
//    		    navigator.clipboard.writeText(arguments[0]);
//    		""", finalHtml);
//	     WebElement data1= wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id='prompt-textarea']")));
//		     data1.click();
//		     js.executeScript("""
//		    		    const textarea = arguments[0];
//		    		    textarea.focus();
//		    		    textarea.value = arguments[1];
//		    		    textarea.dispatchEvent(new Event('input', { bubbles: true }));
//		    		""", data1, finalHtml);
//		//driver.close();
//	      driver.switchTo().defaultContent();
//	}
//	
//	private String normalizeForChatGPT(String html) {
//
//	   Document doc = Jsoup.parse(html);
//
//	    /* 1️⃣ Emoji <img> → unicode */
//	    doc.select("img").forEach(img -> {
//	        String emoji = img.attr("alt");
//	        if (emoji == null || emoji.isBlank()) {
//	            emoji = img.attr("aria-label");
//	        }
//	        if (emoji != null && !emoji.isBlank()) {
//	            img.replaceWith(new TextNode(emoji));
//	        } else {
//	            img.remove();
//	        }
//	    });
//
//	    /* 2️⃣ Preserve bold & italic using placeholders */
//	    doc.select("b, strong").forEach(e -> e.tagName("BOLD"));
//	    doc.select("i, em").forEach(e -> e.tagName("ITALIC"));
//
//	    /* 3️⃣ Bullets for <li> */
//	    doc.select("li").forEach(li -> li.prependText("• "));
//
//	    /* 4️⃣ Block → newline */
//	    for (Element el : doc.select("p, div, li")) {
//	        el.after("\n");
//	        el.unwrap();
//	    }
//
//	    /* 5️⃣ Cleanup */
//	    String text = doc.body().html()
//	            .replaceAll("(?i)<br\\s*/?>", "\n")
//	            .replaceAll("<[^>]+>", "")
//	            .replace("&nbsp;", " ")
//	            .replace("&amp;", "&");
//
//	    /* 6️⃣ Restore formatting (UNICODE, not *) */
//	    text = text
//	            .replace("BOLD", "")
//	            .replace("ITALIC", "");
//
//	    StringBuilder out = new StringBuilder();
//	    boolean bulletContext = false;
//
//	    for (String raw : text.split("\\n")) {
//
//	        String line = raw.trim();
//	        if (line.isEmpty()) continue;
//
//	        /* Heading detection */
//	        if (line.endsWith(":") && !line.startsWith("•")) {
//	            bulletContext = true;
//	            out.append(toUnicodeBold(line)).append("\n");
//	            continue;
//	        }
//
//	        if (line.length() > 140) bulletContext = false;
//
//	        /* Bullet normalization */
//	        if (line.startsWith("•")) {
//	            out.append(line).append("\n");
//	        } else if (bulletContext) {
//	            out.append("• ").append(line).append("\n");
//	        } else {
//	            out.append(line).append("\n");
//	        }
//	    }
//
//	    return out.toString().trim();
//}
//
//
////	private String normalizeForChatGPT(String html) {
////    Document doc = Jsoup.parse(html);
////
////    // 1️⃣ Convert emoji <img> → unicode
////    doc.select("img").forEach(img -> {
////        String emoji = img.attr("alt");
////        if (emoji == null || emoji.isBlank()) {
////            emoji = img.attr("aria-label");
////        }
////        if (emoji != null && !emoji.isBlank()) {
////            img.replaceWith(new TextNode(emoji));
////        } else {
////            img.remove();
////        }
////    });
////
////    // 2️⃣ Add bullet to <li>
////    doc.select("li").forEach(li -> li.prependText("• "));
////
////    // 3️⃣ Convert blocks to new lines
////    for (Element el : doc.select("p, div, li")) {
////        el.after("\n");
////        el.unwrap();
////    }
////
////    String body = doc.body().html()
////            .replaceAll("(?i)<br\\s*/?>", "\n")
////            .replaceAll("<[^>]+>", ""); // REMOVE ALL TAGS
////
////    String[] lines = body.split("\\n");
////
////    StringBuilder out = new StringBuilder();
////    boolean bulletContext = false;
////
////    for (String line : lines) {
////
////        line = line.trim();
////        if (line.isEmpty()) continue;
////
////        if (line.endsWith(":")) {
////            bulletContext = true;
////            out.append(line).append("\n");
////            continue;
////        }
////
////        if (line.length() > 140) bulletContext = false;
////
////        if (line.startsWith("•")) {
////            out.append(line).append("\n");
////        } else if (bulletContext) {
////            out.append("• ").append(line).append("\n");
////        } else {
////            out.append(line).append("\n");
////        }
////    }
////
////    return out.toString().trim();
////}
//
//	
//	private String toUnicodeBold(String input) {
//	    StringBuilder sb = new StringBuilder();
//	    for (char c : input.toCharArray()) {
//	        if (c >= 'A' && c <= 'Z') sb.append((char)(c - 'A' + 0x1D400));
//	        else if (c >= 'a' && c <= 'z') sb.append((char)(c - 'a' + 0x1D41A));
//	        else if (c >= '0' && c <= '9') sb.append((char)(c - '0' + 0x1D7CE));
//	        else sb.append(c);
//	    }
//	    return sb.toString();
//	
//	}
////	private String boldOnlyHeadings(String text) {
////
////	    StringBuilder result = new StringBuilder();
////
////	    for (String line : text.split("\\n")) {
////
////	        String trimmed = line.trim();
////
////	        // Heading rule
////	        if (
////	            trimmed.endsWith(":") && !trimmed.startsWith("•")
////	        ) {
////	            result.append(toUnicodeBold(line)).append("\n");
////	        } else {
////	            result.append(line).append("\n");
////	        }
////	    }
////
////	    return result.toString().trim();
////	}
//}
//
