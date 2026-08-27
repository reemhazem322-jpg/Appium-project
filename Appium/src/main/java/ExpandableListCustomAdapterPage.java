import com.google.common.collect.ImmutableMap;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.remote.RemoteWebElement;

public class ExpandableListCustomAdapterPage {
    AndroidDriver driver;

    public ExpandableListCustomAdapterPage(AndroidDriver driver) {
        this.driver = driver;
    }

    // locator of people names: //android.widget.TextView[@text="People Names"]
    public final By people_names = AppiumBy.xpath("//android.widget.TextView[@text='People Names']");


    // Method to perform a long click on the "People Names" element
    public void longClickOnPeopleNames() {
        ((JavascriptExecutor) driver).executeScript("mobile: longClickGesture", ImmutableMap.of(
                "elementId", ((RemoteWebElement) driver.findElement(people_names)).getId()
        ));

    }
}
