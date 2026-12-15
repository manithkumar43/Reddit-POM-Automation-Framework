package pomframework.utils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

/** Writes failure screenshots below app/test-output/screenshots. */
public final class ScreenshotUtils {
    private static final DateTimeFormatter TIMESTAMP = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss-SSS");

    private ScreenshotUtils() { }

    public static String captureScreenshot(WebDriver driver, String testName) {
        if (!(driver instanceof TakesScreenshot screenshotDriver)) return null;
        String safeName = testName.replaceAll("[^A-Za-z0-9._-]", "_");
        Path destination = Path.of("test-output", "screenshots",
                safeName + "-" + LocalDateTime.now().format(TIMESTAMP) + ".png");
        try {
            Files.createDirectories(destination.getParent());
            Files.write(destination, screenshotDriver.getScreenshotAs(OutputType.BYTES));
            return destination.toString();
        } catch (IOException | RuntimeException exception) {
            System.err.println("Could not capture screenshot: " + exception.getMessage());
            return null;
        }
    }
}
