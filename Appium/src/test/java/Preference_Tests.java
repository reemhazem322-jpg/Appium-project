import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Preference_Tests extends BaseClass{
    HomePage homePage;
    PreferencePage preferencePage;

    @BeforeMethod
    public void setUp() throws Exception {
        super.setUp(); // Call the setUp method from BaseClass to initialize the driver
        homePage = new HomePage(driver); // Initialize the HomePage with the driver
        preferencePage = new PreferencePage(driver); // Initialize the PreferencePage with the driver

    }

    @Test
    public void testClickOnPreferenceDependencies() {
        homePage.clickOnElementByNumber(9); // Click on the "Preference" element (index 9)
        preferencePage.clickOnPreferenceDependencies(); // Click on the "Preference dependencies" element
    }

    @AfterMethod
    public void tearDown() {
        super.tearDown(); // Call the tearDown method from BaseClass to quit the driver
    }


}
