package pomframework.base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import pomframework.driver.DriverManager;


/** TestNG lifecycle base. Generated test classes in pomframework.tests should extend this class. */
public abstract class BaseTest {
    protected WebDriver driver;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        DriverManager.initializeDriver();
        driver = DriverManager.getDriver();
        driver.manage().window().maximize();
        
    }


    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverManager.quitDriver();
    }
}
