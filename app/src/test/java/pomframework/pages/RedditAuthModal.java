package pomframework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import pomframework.base.BasePage;

public class RedditAuthModal extends BasePage {
    @FindBy(css = "faceplate-text-input[name='username']")
    private WebElement usernameField;

    @FindBy(css = "faceplate-text-input[name='password']")
    private WebElement passwordField;

    @FindBy(xpath = "//button[normalize-space(.)='Log In']")
    private WebElement loginSubmitButton;

    @FindBy(css = "auth-flow-modal")
    private WebElement modalContainer;

    public RedditAuthModal(WebDriver driver) {
        super(driver);
    }

    public void performLogin(String username, String password) {
        typeIntoInput(usernameField, username);
        typeIntoInput(passwordField, password);
        click(loginSubmitButton);
    }

    public boolean isModalVisible() {
        return isDisplayed(modalContainer);
    }

    private void typeIntoInput(WebElement component, String text) {
        WebElement visibleComponent = waitUtils.waitForVisibility(component);
        WebElement input = visibleComponent.getShadowRoot().findElement(By.cssSelector("input"));
        WebElement visibleInput = waitUtils.waitForVisibility(input);
        visibleInput.clear();
        visibleInput.sendKeys(text);
    }
}