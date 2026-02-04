package base;



import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;


import utils.ScreenshotUtil;

public class TestListener implements ITestListener  {
	
	
	private static final Logger log =
            LoggerFactory.getLogger(TestListener.class);

    @Override
    public void onTestStart(ITestResult result) {
        log.info("▶️ Test Started: {}", result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        log.info("✅ Test Passed: {}", result.getMethod().getMethodName());
    }

    @Override
    public void onTestFailure(ITestResult result) {

        String testName = result.getMethod().getMethodName();
        log.error("❌ TEST FAILED: {}", testName, result.getThrowable());

        WebDriver driver = DriverManager.getDriver();

        if (driver != null) {
            String screenshotPath =
                    ScreenshotUtil.captureScreenshot(driver, testName);

            log.error("📸 Screenshot saved at: {}", screenshotPath);
        } else {
            log.error("⚠️ WebDriver is NULL — screenshot not captured");
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        log.warn("⏭️ Test Skipped: {}", result.getMethod().getMethodName());
    }

    @Override
    public void onStart(ITestContext context) {
        log.info("🚀 Test Suite Started: {}", context.getName());
    }

    @Override
    public void onFinish(ITestContext context) {
        log.info("🏁 Test Suite Finished: {}", context.getName());
    }
	}


