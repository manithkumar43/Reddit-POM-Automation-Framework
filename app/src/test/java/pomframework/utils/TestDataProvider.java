package pomframework.utils;

import org.testng.annotations.DataProvider;

/** Example data-provider location. Replace the sample values with non-sensitive test data. */
public final class TestDataProvider {
    private TestDataProvider() { }

    @DataProvider(name = "sampleText")
    public static Object[][] sampleText() {
        return new Object[][] {{ "replace with test data" }};
    }
}
