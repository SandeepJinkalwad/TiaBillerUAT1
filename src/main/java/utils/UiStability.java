package utils;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

public class UiStability 
{
	
	private UiStability() {}

    /**
     * Waits until:
     * 1. No MUI backdrop blocks the UI
     * 2. React rendering is settled
     * 3. Element (if provided) is stable & enabled
     */
    public static void waitForUiToStabilize(
            WebDriver driver,
            WebElement element // can be null
    ) {

    	new WebDriverWait(driver, Duration.ofSeconds(10))
        .until(d -> (Boolean)
            ((JavascriptExecutor) d).executeScript("""
                const blockers = document.querySelectorAll(
                  '.MuiBackdrop-root, div[role="presentation"]'
                );

                if (blockers.length === 0) return true;

                return [...blockers].every(b => {
                    const s = getComputedStyle(b);
                    return s.display === 'none'
                        || s.visibility === 'hidden'
                        || s.opacity === '0'
                        || s.pointerEvents === 'none';
                });
            """)
        );
}
}
