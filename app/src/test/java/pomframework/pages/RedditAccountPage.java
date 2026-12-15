
package pomframework.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import pomframework.base.BasePage;

/**
 * Page Object for Reddit Account Settings.
 */
public class RedditAccountPage extends BasePage {

    // Account page container
    @FindBy(css = "settings-account-section")
    private WebElement accountSection;

    // Account sections
    @FindBy(xpath = "//h2[normalize-space()='General']")
    private WebElement generalSection;


    @FindBy(xpath = "//h2[normalize-space()='Account authorization']")
    private WebElement authorizationSection;

    @FindBy(xpath = "//h2[normalize-space()='Apps']")
    private WebElement appsSection;

    @FindBy(xpath = "//h2[normalize-space()='Reddit Premium']")
    private WebElement redditPremiumSection;

    @FindBy(xpath = "//h2[normalize-space()='Advanced']")
    private WebElement advancedSection;

    // Location customization
    @FindBy(css = "[data-testid='country']")
    private WebElement locationCustomization;

    // Account authorization elements
    @FindBy(css = "[data-testid='google']")
    private WebElement googleConnection;

    @FindBy(css = "[data-testid='apple']")
    private WebElement appleConnection;

    @FindBy(css = "[data-testid='2fa']")
    private WebElement twoFactorAuthentication;

    // Apps
    @FindBy(css = "a[data-testid='oauth-app-settings-link']")
    private WebElement oauthAppSettings;

    @FindBy(css = "a[data-testid='developer-platform-link']")
    private WebElement developerPlatformLink;

    // Reddit Premium
    @FindBy(css = "a[data-testid='all-premium-benefits']")
    private WebElement premiumBenefits;

    // Advanced
    @FindBy(css = "[data-testid='delete-account']")
    private WebElement deleteAccountSection;

    public RedditAccountPage(WebDriver driver) {
        super(driver);
    }

    public boolean isAccountPageLoaded() {
        return waitUtils.waitForVisibility(accountSection).isDisplayed();
    }

    public boolean areAccountSectionsDisplayed() {

        return waitUtils.waitForVisibility(generalSection).isDisplayed()
                && waitUtils.waitForVisibility(authorizationSection).isDisplayed()
                && waitUtils.waitForVisibility(appsSection).isDisplayed()
                && waitUtils.waitForVisibility(redditPremiumSection).isDisplayed()
                && waitUtils.waitForVisibility(advancedSection).isDisplayed();
    }

    public boolean isLocationCustomizationDisplayed() {
        return waitUtils.waitForVisibility(locationCustomization).isDisplayed();
    }

    public boolean areAccountAuthorizationOptionsDisplayed() {

        return waitUtils.waitForVisibility(googleConnection).isDisplayed()
                && waitUtils.waitForVisibility(appleConnection).isDisplayed()
                && waitUtils.waitForVisibility(twoFactorAuthentication).isDisplayed();
    }

    public boolean areAppSettingsDisplayed() {

        return waitUtils.waitForVisibility(oauthAppSettings).isDisplayed()
                && waitUtils.waitForVisibility(developerPlatformLink).isDisplayed();
    }

    public boolean isPremiumSectionDisplayed() {
        return waitUtils.waitForVisibility(premiumBenefits).isDisplayed();
    }

    public boolean isDeleteAccountSectionDisplayed() {
        return waitUtils.waitForVisibility(deleteAccountSection).isDisplayed();
    }
}
