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

    @Test(dataProvider = "loginData", dataProviderClass = ExcelDataProvider.class, description = "TC-003: Verify Reddit Settings and Account Page")
    public void testSettingsNavigation(String username, String password) {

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

        RedditSettingsPage settingsPage = new RedditSettingsPage(driver);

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
        RedditAccountPage accountPage = new RedditAccountPage(driver);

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
                "Google, Apple and Two-factor authentication options should be displayed.");

        // 14. Verify Apps settings
        Assert.assertTrue(
                accountPage.areAppSettingsDisplayed(),
                "OAuth and Developer Platform settings should be displayed.");

        // 15. Verify Reddit Premium
        Assert.assertTrue(
                accountPage.isPremiumSectionDisplayed(),
                "Reddit Premium section should be displayed.");

        // 16. Verify Advanced section
        Assert.assertTrue(
                accountPage.isDeleteAccountSectionDisplayed(),
                "Delete account section should be displayed.");
    }
}