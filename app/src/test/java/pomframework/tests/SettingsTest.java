
package pomframework.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import pomframework.base.BaseTest;
import pomframework.pages.RedditAccountPage;
import pomframework.pages.RedditAuthModal;
import pomframework.pages.RedditHomePage;
import pomframework.pages.RedditSettingsPage;
import pomframework.utils.ConfigReader;
import pomframework.utils.ExcelDataProvider;
import pomframework.utils.ManualVerificationHandler;

public class SettingsTest extends BaseTest {

    /**
     * TC-003: Verify Reddit Settings and Account Page
     * Also verifies that the Email Address popup opens and closes.
     */
    @Test(
        dataProvider = "loginData",
        dataProviderClass = ExcelDataProvider.class,
        description = "TC-003: Verify Reddit Settings and Account Page"
    )
    public void testSettingsNavigation(
            String username, String password) {

        // 1. Open Reddit
        driver.get(ConfigReader.get("baseUrl"));

        // 2. Complete manual verification
        ManualVerificationHandler.waitForManualVerification();

        // 3. Login
        RedditHomePage homePage = new RedditHomePage(driver);
        homePage.clickLogin();

        RedditAuthModal authModal = new RedditAuthModal(driver);

        Assert.assertTrue(
                authModal.isModalVisible(),
                "Login modal should be visible.");

        authModal.performLogin(username, password);

        // 4. Verify successful login
        Assert.assertTrue(
                homePage.isLoggedIn(),
                "Login failed. User is not logged in.");

        // 5. Navigate to Settings
        homePage.openMenu();
        homePage.clickSettings();

        RedditSettingsPage settingsPage =
                new RedditSettingsPage(driver);

        // 6. Verify Settings page
        Assert.assertTrue(
                settingsPage.isSettingsPageLoaded(),
                "Settings page should be loaded.");

        // 7. Verify all Settings tabs
        Assert.assertTrue(
                settingsPage.areAllSettingsTabsDisplayed(),
                "All Settings tabs should be displayed.");

        // 8. Navigate to Account tab
        settingsPage.clickAccountTab();

        // 9. Initialize Account Page
        RedditAccountPage accountPage =
                new RedditAccountPage(driver);

        // 10. Verify Account page loaded
        Assert.assertTrue(
                accountPage.isAccountPageLoaded(),
                "Account page should be loaded.");

        // 11. Verify Account sections
        Assert.assertTrue(
                accountPage.areAccountSectionsDisplayed(),
                "All Account sections should be displayed.");

        // 12. Verify Location customization
        Assert.assertTrue(
                accountPage.isLocationCustomizationDisplayed(),
                "Location customization should be displayed.");

        // 13. Verify Account authorization options
        Assert.assertTrue(
                accountPage.areAccountAuthorizationOptionsDisplayed(),
                "Google, Apple and Two-factor authentication options "
                        + "should be displayed.");

        // 14. Verify Apps settings
        Assert.assertTrue(
                accountPage.areAppSettingsDisplayed(),
                "OAuth and Developer Platform settings "
                        + "should be displayed.");

        // 15. Verify Reddit Premium
        Assert.assertTrue(
                accountPage.isPremiumSectionDisplayed(),
                "Reddit Premium section should be displayed.");

        // 16. Verify Advanced section
        Assert.assertTrue(
                accountPage.isDeleteAccountSectionDisplayed(),
                "Delete account section should be displayed.");

        // 17. Open Email Address popup
        accountPage.clickEmailAddress();

        // 18. Verify Email popup
        Assert.assertTrue(
                accountPage.isEmailModalDisplayed(),
                "Email Address popup should be displayed.");

        // 19. Verify Password field
        Assert.assertTrue(
                accountPage.isPasswordFieldDisplayed(),
                "Password field should be displayed.");

        // 20. Verify New Email field
        Assert.assertTrue(
                accountPage.isNewEmailFieldDisplayed(),
                "New Email field should be displayed.");

        // 21. Verify Save button
        Assert.assertTrue(
                accountPage.isSaveButtonDisplayed(),
                "Save button should be displayed.");

        // 22. Verify Cancel button
        Assert.assertTrue(
                accountPage.isCancelButtonDisplayed(),
                "Cancel button should be displayed.");

        // 23. Click Cancel
        accountPage.clickCancelEmail();

        // 24. Verify popup is closed
        Assert.assertTrue(
                accountPage.isEmailModalClosed(),
                "Email Address popup should close after clicking Cancel.");
    }

    /**
     * Common navigation method for email update negative tests.
     */
    private RedditAccountPage openEmailAddressPopup(
            String username, String loginPassword) {

        // 1. Open Reddit
        driver.get(ConfigReader.get("baseUrl"));

        // 2. Complete manual verification
        ManualVerificationHandler.waitForManualVerification();

        // 3. Login
        RedditHomePage homePage = new RedditHomePage(driver);
        homePage.clickLogin();

        RedditAuthModal authModal =
                new RedditAuthModal(driver);

        Assert.assertTrue(
                authModal.isModalVisible(),
                "Login modal should be visible.");

        authModal.performLogin(username, loginPassword);

        // 4. Verify login
        Assert.assertTrue(
                homePage.isLoggedIn(),
                "Login failed.");

        // 5. Navigate to Settings
        homePage.openMenu();
        homePage.clickSettings();

        RedditSettingsPage settingsPage =
                new RedditSettingsPage(driver);

        Assert.assertTrue(
                settingsPage.isSettingsPageLoaded(),
                "Settings page should be loaded.");

        // 6. Navigate to Account
        settingsPage.clickAccountTab();

        RedditAccountPage accountPage =
                new RedditAccountPage(driver);

        Assert.assertTrue(
                accountPage.isAccountPageLoaded(),
                "Account page should be loaded.");

        // 7. Open Email Address popup
        accountPage.clickEmailAddress();

        Assert.assertTrue(
                accountPage.isEmailModalDisplayed(),
                "Email Address popup should be displayed.");

        return accountPage;
    }

    /**
     * TC-004: Valid password + Invalid email.
     * Verify inline email validation error.
     */
    @Test(
        dataProvider = "emailNegativeData",
        dataProviderClass = ExcelDataProvider.class,
        description = "TC-004: Verify error for invalid email "
                + "with valid password"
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
                validPassword, invalidEmail);

        // Verify inline email validation
        Assert.assertTrue(
        accountPage.isEmailValidationErrorDisplayed(),
        "Email validation error should be displayed.");

Assert.assertTrue(
        accountPage.getEmailValidationErrorMessage()
                .contains("Please include an '@'"),
        "Expected invalid email validation message was not displayed.");
    }

    /**
     * TC-005: Invalid password + Valid email.
     * Verify incorrect password snackbar.
     */
    @Test(
        dataProvider = "emailNegativeData",
        dataProviderClass = ExcelDataProvider.class,
        description = "TC-005: Verify error for invalid password "
                + "with valid email"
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
                invalidPassword, validEmail);

        // Submit the form
        accountPage.clickSaveEmail();

        // Verify incorrect password snackbar
        Assert.assertTrue(
                accountPage.isIncorrectPasswordErrorDisplayed(),
                "Incorrect password error should be displayed.");
    }
}
