package pomframework.report;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import java.nio.file.Path;

/** Singleton Extent Reports configuration. */
public final class ExtentManager {
    private static ExtentReports extent;

    private ExtentManager() { }

    public static synchronized ExtentReports getExtentReports() {
        if (extent == null) {
            Path reportPath = Path.of("test-output", "ExtentReport.html");
            ExtentSparkReporter reporter = new ExtentSparkReporter(reportPath.toString());
            extent = new ExtentReports();
            extent.attachReporter(reporter);
            extent.setSystemInfo("Framework", "POMFramework");
            extent.setSystemInfo("Browser", pomframework.utils.ConfigReader.get("browser", "chrome"));
        }
        return extent;
    }
}
