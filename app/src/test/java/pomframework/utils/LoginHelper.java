
package pomframework.utils;

import org.openqa.selenium.WebDriver;

import pomframework.pages.RedditAuthModal;
import pomframework.pages.RedditHomePage;

/**
 * Reusable login operations for Reddit tests.
 */
public final class LoginHelper {

    private LoginHelper() {
        // Prevent object creation
    }

    public static RedditHomePage login(
            WebDriver driver,
            String username,
            String password) {

        RedditHomePage homePage = new RedditHomePage(driver);

        homePage.clickLogin();

        RedditAuthModal authModal = new RedditAuthModal(driver);

        if (!authModal.isModalVisible()) {
            throw new IllegalStateException(
                    "Login modal was not displayed.");
        }

        authModal.performLogin(username, password);

        return homePage;
    }
}
