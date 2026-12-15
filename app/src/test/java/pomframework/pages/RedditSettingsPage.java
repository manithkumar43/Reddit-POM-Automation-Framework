package pomframework.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.FindBy;

import pomframework.base.BasePage;


public class RedditSettingsPage extends BasePage {

    @FindBy(id = "settings-tabgroup")
    private WebElement settingsTabGroup;

    @FindBy(css = "#settings-tabgroup a[href='/settings/account']")
    private WebElement accountTab;

    @FindBy(css = "#settings-tabgroup a[href='/settings/profile']")
    private WebElement profileTab;

    @FindBy(css = "#settings-tabgroup a[href='/settings/privacy']")
    private WebElement privacyTab;

    @FindBy(css = "#settings-tabgroup a[href='/settings/preferences']")
    private WebElement preferencesTab;

    @FindBy(css = "#settings-tabgroup a[href='/settings/notifications']")
    private WebElement notificationsTab;

    @FindBy(css = "#settings-tabgroup a[href='/settings/emails']")
    private WebElement emailTab;

    public RedditSettingsPage(WebDriver driver) {
        super(driver);
    }

    public boolean isSettingsPageLoaded() {
        try {
            waitUtils.waitForVisibility(settingsTabGroup);

            return driver.getCurrentUrl().contains("/settings/");

        } catch (Exception e) {
            return false;
        }
    }

    public boolean areAllSettingsTabsDisplayed() {

        return waitUtils.waitForVisibility(accountTab).isDisplayed()
                && profileTab.isDisplayed()
                && privacyTab.isDisplayed()
                && preferencesTab.isDisplayed()
                && notificationsTab.isDisplayed()
                && emailTab.isDisplayed();
    }

    public void clickProfileTab() {
        waitUtils.waitForClickable(profileTab).click();
    }

    public boolean isProfileTabSelected() {
        try {
            waitUtils.waitForVisibility(profileTab);

            return profileTab.getAttribute("class").contains("tab-selected")
                    && driver.getCurrentUrl().contains("/settings/profile");

        } catch (Exception e) {
            return false;
        }
    }
     public void clickAccountTab() {
        waitUtils.waitForClickable(accountTab).click();
    }
}