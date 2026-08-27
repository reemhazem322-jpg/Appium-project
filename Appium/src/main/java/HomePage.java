import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class HomePage {

     // Declare the AndroidDriver as a class-level variable
     AndroidDriver driver;

     // Constructor to initialize the AndroidDriver
     public HomePage(AndroidDriver driver) {
         this.driver = driver;
     }


    public final By all_elements = AppiumBy.xpath("//android.widget.ListView//android.widget.TextView");


    // Method to click on an element by its number (index)
    public void clickOnElementByNumber(int locator) {
        driver.findElements(all_elements).get(locator).click();
    }

}
