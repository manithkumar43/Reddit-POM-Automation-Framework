package pomframework.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import pomframework.base.BasePage;


public class RedditHomePage extends BasePage {
    @FindBy(id = "login-button")
    private WebElement loginButton;

    // Logged-in user menu button
    @FindBy(id = "expand-user-drawer-button")
    private WebElement userMenuButton;
    
    // Logged-in user avatar
    @FindBy(id = "user-drawer-avatar-logged-in")
    private WebElement loggedInUserAvatar;


    @FindBy(css = "a[href='/settings/']")
    private WebElement settingsLink;

    public RedditHomePage(WebDriver driver) {
        super(driver);
    }

    public void clickLogin() {
        click(loginButton);
    }

    public boolean isLoggedIn() {

        try {
            waitUtils.waitForVisibility(userMenuButton);
            waitUtils.waitForVisibility(loggedInUserAvatar);
            return userMenuButton.isDisplayed() && loggedInUserAvatar.isDisplayed();

        } catch (Exception e) {
            System.out.println("Login verification failed!");
            System.out.println("Exception: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    public void openMenu() {
        click(userMenuButton);
    }

    public void clickSettings() {
        waitUtils.waitForClickable(settingsLink).click();
    }
}