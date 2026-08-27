import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class PreferenceDependenciesTests extends BaseClass {

    @BeforeMethod
    public void preSetup() {
        HomePage homePage = new HomePage(driver);
        homePage.clickOnElementByNumber(9); // Click on "Preference"

        PreferencePage preferencePage = new PreferencePage(driver);
        preferencePage.clickOnPreferenceDependencies(); // Click on "Preference dependencies"
    }



    @Test
    public void clickOnWifiCheckbox() {

        PreferenceDependenciesPage page = new PreferenceDependenciesPage(driver);
        page.clickOnWifiCheckbox();
        page.clickOnWifiSettings();
        page.writeInWifiSettingsInput("My Wi-Fi Network");
    }


    @AfterMethod
    public void postSetup() {
        driver.navigate().back(); // Navigate back to the previous screen
    }

}
