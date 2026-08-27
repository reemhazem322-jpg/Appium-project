import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class ViewsPage {
    AndroidDriver driver;
    public ViewsPage(AndroidDriver driver) {
        this.driver = driver;
    }
    // expandable list locators with accessibility id: Expandable Lists]
    public final By expandable_list = AppiumBy.accessibilityId("Expandable Lists");
    // Method to click on the "Expandable Lists" element
    public void clickOnExpandableList() {
        driver.findElement(expandable_list).click();
    }

}
