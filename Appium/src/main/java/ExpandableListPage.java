import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class ExpandableListPage {
    AndroidDriver driver;
    public ExpandableListPage(AndroidDriver driver) {
        this.driver = driver;
    }
    // loctaor of custom adapter
    public final By custom_adapter = AppiumBy.xpath("//android.widget.TextView[@text='1. Custom Adapter']");

    // Method to click on the "Custom Adapter" element
    public void clickOnCustomAdapter() {
        driver.findElement(custom_adapter).click();
    }
}
