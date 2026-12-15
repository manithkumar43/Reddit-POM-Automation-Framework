package pomframework.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import pomframework.utils.WaitUtils;

/** Page Object base with PageFactory initialization and explicit wait-based actions. */
public abstract class BasePage {
    protected final WebDriver driver;
    protected final WaitUtils waitUtils;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver);
        PageFactory.initElements(driver, this);
    }

    protected void click(WebElement element) {
        waitUtils.waitForClickable(element).click();
    }

    protected void type(WebElement element, String text) {
        WebElement visibleElement = waitUtils.waitForVisibility(element);
        visibleElement.clear();
        visibleElement.sendKeys(text);
    }

    protected String getText(WebElement element) {
        return waitUtils.waitForVisibility(element).getText();
    }

    protected boolean isDisplayed(WebElement element) {
        return waitUtils.waitForVisibility(element).isDisplayed();
    }
}
