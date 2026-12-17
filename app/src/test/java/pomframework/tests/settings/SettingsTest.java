
package pomframework.tests.settings;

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

public class SettingsTest extends BaseTest {

    @Test(
        dataProvider = "loginData",
        dataProviderClass = ExcelDataProvider.class,
        description = "Verify Reddit Settings and Account Page"
    )
    public void testSettingsNavigation(String username, String password) {

        // 1. Open Reddit
        driver.get(ConfigReader.get("baseUrl"));

        // 2. Complete manual verification
        ManualVerificationHandler.waitForManualVerification();

        // 3. Login using LoginHelper
        RedditHomePage homePage =
                LoginHelper.login(driver, username, password);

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

        RedditAccountPage accountPage =
                new RedditAccountPage(driver);

        // 9. Verify Account page loaded
        Assert.assertTrue(
                accountPage.isAccountPageLoaded(),
                "Account page should be loaded.");

        // 10. Verify Account sections
        Assert.assertTrue(
                accountPage.areAccountSectionsDisplayed(),
                "All Account sections should be displayed.");

        // 11. Verify Location customization
        Assert.assertTrue(
                accountPage.isLocationCustomizationDisplayed(),
                "Location customization should be displayed.");

        // 12. Verify Account authorization options
        Assert.assertTrue(
                accountPage.areAccountAuthorizationOptionsDisplayed(),
                "Google, Apple and Two-factor authentication options should be displayed.");

        // 13. Verify Apps settings
        Assert.assertTrue(
                accountPage.areAppSettingsDisplayed(),
                "OAuth and Developer Platform settings should be displayed.");

        // 14. Verify Reddit Premium
        Assert.assertTrue(
                accountPage.isPremiumSectionDisplayed(),
                "Reddit Premium section should be displayed.");

        // 15. Verify Advanced section
        Assert.assertTrue(
                accountPage.isDeleteAccountSectionDisplayed(),
                "Delete account section should be displayed.");
    }
}
