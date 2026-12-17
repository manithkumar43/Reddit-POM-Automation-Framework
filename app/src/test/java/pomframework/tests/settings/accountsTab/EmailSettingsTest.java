
package pomframework.tests.settings.accountsTab;

import org.testng.Assert;
import org.testng.annotations.Test;

import pomframework.base.BaseTest;
import pomframework.pages.RedditAccountPage;
import pomframework.pages.RedditHomePage;
import pomframework.pages.RedditSettingsPage;
import pomframework.utils.ConfigReader;
import pomframework.utils.ExcelDataProvider;
import pomframework.utils.LoginHelper;
import pomframework.utils.ManualVerificationHandler;

public class EmailSettingsTest extends BaseTest {

    /**
     * Reusable navigation to the Email Address popup.
     */
    private RedditAccountPage openEmailAddressPopup(
            String username,
            String loginPassword) {

        // 1. Launch Reddit
        driver.get(ConfigReader.get("baseUrl"));

        // 2. Complete manual verification
        ManualVerificationHandler.waitForManualVerification();

        // 3. Login
        RedditHomePage homePage =
                LoginHelper.login(driver, username, loginPassword);

        Assert.assertTrue(
                homePage.isLoggedIn(),
                "Login failed. User is not logged in.");

        // 4. Navigate to Settings
        homePage.openMenu();
        homePage.clickSettings();

        RedditSettingsPage settingsPage =
                new RedditSettingsPage(driver);

        Assert.assertTrue(
                settingsPage.isSettingsPageLoaded(),
                "Settings page should be loaded.");

        // 5. Navigate to Account
        settingsPage.clickAccountTab();

        RedditAccountPage accountPage =
                new RedditAccountPage(driver);

        Assert.assertTrue(
                accountPage.isAccountPageLoaded(),
                "Account Settings page should be loaded.");

        // 6. Open Email Address popup
        accountPage.clickEmailAddress();

        Assert.assertTrue(
                accountPage.isEmailModalDisplayed(),
                "Email Address popup should be displayed.");

        return accountPage;
    }

    // ------------------------------------------------
    // TC-003: Verify Email Address popup controls
    // ------------------------------------------------

    @Test(
        dataProvider = "loginData",
        dataProviderClass = ExcelDataProvider.class,
        description = "TC-003: Verify Email Address popup controls"
    )
    public void testEmailAddressPopup(String username, String password) {

        RedditAccountPage accountPage =
                openEmailAddressPopup(username, password);

        // Verify Password field
        Assert.assertTrue(
                accountPage.isPasswordFieldDisplayed(),
                "Password field should be displayed.");

        // Verify New Email field
        Assert.assertTrue(
                accountPage.isNewEmailFieldDisplayed(),
                "New Email field should be displayed.");

        // Verify Save button
        Assert.assertTrue(
                accountPage.isSaveButtonDisplayed(),
                "Save button should be displayed.");

        // Verify Cancel button
        Assert.assertTrue(
                accountPage.isCancelButtonDisplayed(),
                "Cancel button should be displayed.");

        // Click Cancel
        accountPage.clickCancelEmail();

        // Verify popup closed
        Assert.assertTrue(
                accountPage.isEmailModalClosed(),
                "Email Address popup should close after clicking Cancel.");
    }

    // ------------------------------------------------
    // TC-004: Valid password + Invalid email
    // ------------------------------------------------

    @Test(
        dataProvider = "emailNegativeData",
        dataProviderClass = ExcelDataProvider.class,
        description = "TC-004: Verify invalid email validation"
    )
    public void testInvalidEmailWithValidPassword(
            String username,
            String loginPassword,
            String validEmail,
            String validPassword,
            String invalidEmail,
            String invalidPassword) {

        RedditAccountPage accountPage =
                openEmailAddressPopup(username, loginPassword);

        // Enter valid password and invalid email
        accountPage.enterEmailUpdateDetails(
                validPassword,
                invalidEmail);

        // Verify email validation error
        Assert.assertTrue(
                accountPage.isEmailValidationErrorDisplayed(),
                "Email validation error should be displayed.");

        Assert.assertTrue(
                accountPage.getEmailValidationErrorMessage()
                        .contains("Please include an '@'"),
                "Expected invalid email validation message was not displayed.");
    }

    // ------------------------------------------------
    // TC-005: Invalid password + Valid email
    // ------------------------------------------------

    @Test(
        dataProvider = "emailNegativeData",
        dataProviderClass = ExcelDataProvider.class,
        description = "TC-005: Verify incorrect password error"
    )
    public void testInvalidPasswordWithValidEmail(
            String username,
            String loginPassword,
            String validEmail,
            String validPassword,
            String invalidEmail,
            String invalidPassword) {

        RedditAccountPage accountPage =
                openEmailAddressPopup(username, loginPassword);

        // Enter invalid password and valid email
        accountPage.enterEmailUpdateDetails(
                invalidPassword,
                validEmail);

        // Click Save
        accountPage.clickSaveEmail();

        // Verify incorrect password error
        Assert.assertTrue(
                accountPage.isIncorrectPasswordErrorDisplayed(),
                "Incorrect password error should be displayed.");
    }

    // ------------------------------------------------
    // TC-006: Valid password + Valid email
    // ------------------------------------------------

    @Test(
        dataProvider = "emailNegativeData",
        dataProviderClass = ExcelDataProvider.class,
        description = "TC-006: Verify successful email update request"
    )
    public void testSuccessfulEmailUpdate(
            String username,
            String loginPassword,
            String validEmail,
            String validPassword,
            String invalidEmail,
            String invalidPassword) {

        // 1. Launch Reddit
        driver.get(ConfigReader.get("baseUrl"));

        // 2. Complete manual verification
        ManualVerificationHandler.waitForManualVerification();

        // 3. Login
        RedditHomePage homePage =
                LoginHelper.login(driver, username, loginPassword);

        Assert.assertTrue(
                homePage.isLoggedIn(),
                "Login failed. User is not logged in.");

        // 4. Construct Account Settings URL from config
        String baseUrl =
                ConfigReader.get("baseUrl").replaceAll("/+$", "");

        String accountSettingsPath =
                ConfigReader.get("accountSettingsPath");

        String expectedUrl = baseUrl + "/"
                + accountSettingsPath.replaceAll("^/+", "");

        // 5. Navigate only if required
        if (!driver.getCurrentUrl().replaceAll("/+$", "")
                .equals(expectedUrl.replaceAll("/+$", ""))) {

            driver.get(expectedUrl);
        }

        // 6. Initialize Account Page
        RedditAccountPage accountPage =
                new RedditAccountPage(driver);

        // 7. Verify Account Settings page
        Assert.assertTrue(
                accountPage.isAccountPageLoaded(),
                "Account Settings page should be loaded.");

        Assert.assertEquals(
                driver.getCurrentUrl().replaceAll("/+$", ""),
                expectedUrl.replaceAll("/+$", ""),
                "User should be on Account Settings URL.");

        // 8. Open Email Address popup
        accountPage.clickEmailAddress();

        Assert.assertTrue(
                accountPage.isEmailModalDisplayed(),
                "Email Address popup should be displayed.");

        // 9. Enter valid password and valid email
        accountPage.enterEmailUpdateDetails(
                validPassword,
                validEmail);

        // 10. Click Save
        accountPage.clickSaveEmail();

        // 11. Verify confirmation popup
        Assert.assertTrue(
                accountPage.isEmailVerificationModalDisplayed(),
                "Email verification confirmation popup should be displayed.");

        // 12. Verify popup title
        Assert.assertEquals(
                accountPage.getEmailVerificationTitle(),
                "Check your email",
                "Confirmation popup title is incorrect.");

        // 13. Verify confirmation message
        Assert.assertTrue(
                accountPage.getEmailVerificationDescription().contains(
                        "Click the verify link in the email to secure your Reddit account."),
                "Email verification confirmation message should be displayed.");

        // 14. Click Got it
        accountPage.clickEmailVerificationGotIt();
    }
}
