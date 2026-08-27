import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class PreferencePage {
    AndroidDriver driver;
    public PreferencePage(AndroidDriver driver) {
        this.driver = driver;
    }

    // Locators for the elements on the Preference page
    public final By preference_dependencies = AppiumBy.xpath("//android.widget.TextView[@text='3. Preference dependencies']");


    // Method to click on the "Preference dependencies" element
    public void clickOnPreferenceDependencies() {
        driver.findElement(preference_dependencies).click();
    }



}
