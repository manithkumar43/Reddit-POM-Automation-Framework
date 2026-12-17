package pomframework.tests.login;

import org.testng.Assert;
import org.testng.annotations.Test;

import pomframework.base.BaseTest;
import pomframework.pages.RedditAuthModal;
import pomframework.pages.RedditHomePage;
import pomframework.utils.ConfigReader;
import pomframework.utils.ExcelDataProvider;
import pomframework.utils.ManualVerificationHandler;

public class RedditLoginTest extends BaseTest {

    @Test(
        dataProvider = "loginData",
        dataProviderClass = ExcelDataProvider.class,
        description = "TC-001: Verify Successful User Login"
    )
    public void testSuccessfulLogin(String username, String password) {

        // Step 1: Open Reddit
        driver.get(ConfigReader.get("baseUrl"));

        // Step 2: Complete manual CAPTCHA/security verification
        ManualVerificationHandler.waitForManualVerification();

        // Step 3: Initialize Home Page
        RedditHomePage homePage = new RedditHomePage(driver);

        // Step 4: Click Login
        homePage.clickLogin();

        // Step 5: Initialize Authentication Modal
        RedditAuthModal authModal = new RedditAuthModal(driver);

        // Step 6: Verify Authentication Modal
        Assert.assertTrue(
                authModal.isModalVisible(),
                "Authentication modal should be visible before login."
        );

        // Step 7: Enter Credentials and Submit Login
        authModal.performLogin(username, password);

        // Step 8: Verify Successful Login
        Assert.assertTrue(
                homePage.isLoggedIn(),
                "User login failed. Logged-in user menu was not displayed."
        );
    }
}