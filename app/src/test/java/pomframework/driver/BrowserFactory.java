package pomframework.driver;

import java.net.MalformedURLException;
import java.net.URI;
import java.util.Locale;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import pomframework.utils.ConfigReader;

/** Builds browser sessions for local use or Selenium Grid. Selenium Manager resolves local drivers. */
public final class BrowserFactory {
    private BrowserFactory() { }

    public static WebDriver createDriver() {
        String browser = ConfigReader.get("browser", "chrome").toLowerCase(Locale.ROOT);
        String remoteUrl = ConfigReader.get("remoteUrl", "");
        Capabilities options = optionsFor(browser);
        
        if (!remoteUrl.isBlank()) {
            try {
                return new RemoteWebDriver(URI.create(remoteUrl).toURL(), options);
            } catch (MalformedURLException | IllegalArgumentException exception) {
                throw new IllegalArgumentException("Invalid Selenium Grid URL: " + remoteUrl, exception);
            }
        }
        return switch (browser) {
            case "chrome" -> new ChromeDriver((ChromeOptions) options);
            case "firefox" -> new FirefoxDriver((FirefoxOptions) options);
            case "edge" -> new EdgeDriver((EdgeOptions) options);
            default -> throw new IllegalArgumentException(
                    "Unsupported browser '" + browser + "'. Choose chrome, firefox, or edge.");
        };
    }

    private static Capabilities optionsFor(String browser) {
        boolean headless = ConfigReader.getBoolean("headless", false);
        return switch (browser) {
            case "chrome" -> {
                ChromeOptions options = new ChromeOptions();
                options.addArguments("--window-size=1440,1000");
                // Let ChromeDriver create an isolated temporary profile for each session.
                // Reusing a personal Chrome profile can cause profile locks and startup crashes.
                if (headless) options.addArguments("--headless=new");
                yield options;
            }
            case "firefox" -> {
                FirefoxOptions options = new FirefoxOptions();
                if (headless) options.addArguments("-headless");
                yield options;
            }
            case "edge" -> {
                EdgeOptions options = new EdgeOptions();
                options.addArguments("--window-size=1440,1000");
                if (headless) options.addArguments("--headless=new");
                yield options;
            }
            default -> throw new IllegalArgumentException(
                    "Unsupported browser '" + browser + "'. Choose chrome, firefox, or edge.");
        };
    }
}
