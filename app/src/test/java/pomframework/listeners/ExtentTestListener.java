package pomframework.listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

import pomframework.driver.DriverManager;
import pomframework.report.ExtentManager;
import pomframework.report.ExtentTestManager;
import pomframework.utils.ScreenshotUtils;

import java.util.Base64;

public final class ExtentTestListener implements ITestListener {

    private final ExtentReports extent = ExtentManager.getExtentReports();

    @Override
    public void onTestStart(ITestResult result) {

        String name = result.getTestClass().getRealClass().getSimpleName()
                + "." + result.getMethod().getMethodName();

        ExtentTest test = extent.createTest(name);

        if (result.getMethod().getGroups().length > 0) {
            test.assignCategory(result.getMethod().getGroups());
        }

        ExtentTestManager.setTest(test);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        logOutcome("Test passed", result);
    }

    @Override
    public void onTestFailure(ITestResult result) {

        ExtentTest test = currentOrCreate(result);

        test.fail(result.getThrowable());

        WebDriver driver = DriverManager.getDriverOrNull();

        if (driver != null) {

            String screenshot = ScreenshotUtils.captureScreenshot(
                    driver,
                    result.getMethod().getMethodName()
            );

            if (screenshot != null) {

                try {
                    byte[] screenshotBytes =
                            java.nio.file.Files.readAllBytes(
                                    java.nio.file.Path.of(screenshot)
                            );

                    String base64Screenshot =
                            Base64.getEncoder().encodeToString(screenshotBytes);

                    test.addScreenCaptureFromBase64String(
                            base64Screenshot,
                            "Failure Screenshot"
                    );

                } catch (Exception exception) {

                    test.warning(
                            "Screenshot captured but could not be embedded: "
                                    + exception.getMessage()
                    );
                }
            }
        }

        ExtentTestManager.removeTest();
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        ExtentTest test = currentOrCreate(result);

        if (result.getThrowable() != null) {
            test.skip(result.getThrowable());
        } else {
            test.skip("Test skipped");
        }

        ExtentTestManager.removeTest();
    }

    @Override
    public void onFinish(org.testng.ITestContext context) {
        extent.flush();
    }

    private void logOutcome(String message, ITestResult result) {

        currentOrCreate(result).pass(message);

        ExtentTestManager.removeTest();
    }

    private ExtentTest currentOrCreate(ITestResult result) {

        ExtentTest test = ExtentTestManager.getTest();

        return test != null
                ? test
                : extent.createTest(result.getMethod().getMethodName());
    }
}