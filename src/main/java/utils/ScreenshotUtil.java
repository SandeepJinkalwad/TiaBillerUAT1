package utils;

import org.openqa.selenium.*;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;


public class ScreenshotUtil {

	public static String captureScreenshot(WebDriver driver, String testName) {

        String folderPath = "screenshots";
        String filePath =
                folderPath + File.separator + testName + ".png";

        try {
            Files.createDirectories(Paths.get(folderPath));

            File src = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.FILE);

            Files.copy(src.toPath(), Paths.get(filePath));
        } catch (IOException e) {
            e.printStackTrace();
        }
        return filePath;
    }
}

