
package pomframework.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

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

    // Email Address option
    @FindBy(id = "email-modal")
    private WebElement emailAddressButton;

    // Email popup
    @FindBy(id = "settings-email-modal-rpl-modal-card")
    private WebElement emailModal;

    // Email popup buttons
    @FindBy(css = "#settings-email-modal-rpl-modal-card button[slot='primary-button']")
    private WebElement saveEmailButton;

    @FindBy(css = "#settings-email-modal-rpl-modal-card button[slot='secondary-button']")
    private WebElement cancelEmailButton;

    // Email update confirmation popup
    @FindBy(id = "settings-email-modal-verify-rpl-modal-card")
    private WebElement emailVerificationModal;

    @FindBy(id = "settings-email-modal-verify-title")
    private WebElement emailVerificationTitle;

    @FindBy(id = "settings-email-modal-verify-desc")
    private WebElement emailVerificationDescription;

    @FindBy(css = "#settings-email-modal-verify-rpl-modal-card button[slot='primary-button']")
    private WebElement emailVerificationGotItButton;

    public RedditAccountPage(WebDriver driver) {
        super(driver);
    }

    // Account page validations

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

    // Email popup operations

    public void clickEmailAddress() {
        waitUtils.waitForClickable(emailAddressButton).click();
    }

    public boolean isEmailModalDisplayed() {
        return waitUtils.waitForVisibility(emailModal).isDisplayed();
    }

    private WebElement getEmailInputComponent(String inputName) {

        WebElement modal = waitUtils.waitForVisibility(emailModal);

        WebElement emailForm = modal.findElement(
                By.cssSelector("settings-email-modal-form"));

        return emailForm.getShadowRoot().findElement(
                By.cssSelector(
                        "faceplate-text-input[name='" + inputName + "']"));
    }

    private WebElement getActualEmailInput(String inputName) {

        WebElement component = getEmailInputComponent(inputName);

        return component.getShadowRoot().findElement(
                By.cssSelector("input"));
    }

    private boolean isEmailModalInputDisplayed(String inputName) {

        WebElement actualInput = getActualEmailInput(inputName);

        return waitUtils.waitForVisibility(actualInput).isDisplayed();
    }

    public boolean isPasswordFieldDisplayed() {
        return isEmailModalInputDisplayed("password");
    }

    public boolean isNewEmailFieldDisplayed() {
        return isEmailModalInputDisplayed("email");
    }

    public boolean isSaveButtonDisplayed() {
        return waitUtils.waitForVisibility(saveEmailButton).isDisplayed();
    }

    public boolean isCancelButtonDisplayed() {
        return waitUtils.waitForVisibility(cancelEmailButton).isDisplayed();
    }

    public void clickCancelEmail() {
        waitUtils.waitForClickable(cancelEmailButton).click();
    }

    public boolean isEmailModalClosed() {

        try {
            return new WebDriverWait(
                    driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.invisibilityOf(emailModal));

        } catch (TimeoutException e) {
            return false;
        }
    }

    // Email update operations

    public void enterEmailUpdateDetails(
            String password, String email) {

        WebElement passwordInput = getActualEmailInput("password");

        WebElement emailInput = getActualEmailInput("email");

        WebElement visiblePassword = waitUtils.waitForVisibility(passwordInput);

        visiblePassword.clear();
        visiblePassword.sendKeys(password);

        WebElement visibleEmail = waitUtils.waitForVisibility(emailInput);

        visibleEmail.clear();
        visibleEmail.sendKeys(email);

        // Move focus away from email field to trigger validation.
        visibleEmail.sendKeys(Keys.TAB);
    }

    public void clickSaveEmail() {
        waitUtils.waitForClickable(saveEmailButton).click();
    }

    // Invalid email validation

    public String getEmailValidationErrorMessage() {

        WebElement emailComponent = getEmailInputComponent("email");

        WebElement helperComponent = emailComponent.getShadowRoot()
                .findElement(By.cssSelector(
                        "faceplate-form-helper-text[name='email']"));

        WebElement helperText = helperComponent.getShadowRoot()
                .findElement(By.cssSelector("#helper-text"));

        return waitUtils.waitForVisibility(helperText).getText();
    }

    public boolean isEmailValidationErrorDisplayed() {
        return !getEmailValidationErrorMessage().isBlank();
    }
    // Incorrect password validation

    public boolean isIncorrectPasswordErrorDisplayed() {

        WebElement alertController = waitUtils.waitForVisibility(
                driver.findElement(By.cssSelector("alert-controller")));

        WebElement bannerController = alertController.getShadowRoot()
                .findElement(By.cssSelector("banner-controller"));

        WebElement errorBanner = bannerController.getShadowRoot()
                .findElement(By.cssSelector(
                        "faceplate-banner[appearance='error'][msg='Incorrect password']"));

        return waitUtils.waitForVisibility(errorBanner).isDisplayed();
    }

    public boolean isEmailVerificationModalDisplayed() {
        return waitUtils.waitForVisibility(emailVerificationModal).isDisplayed();
    }

    public String getEmailVerificationTitle() {
        return waitUtils.waitForVisibility(emailVerificationTitle).getText();
    }

    public String getEmailVerificationDescription() {
        return waitUtils.waitForVisibility(emailVerificationDescription).getText();
    }

    public void clickEmailVerificationGotIt() {
        waitUtils.waitForClickable(emailVerificationGotItButton).click();
    }
}
