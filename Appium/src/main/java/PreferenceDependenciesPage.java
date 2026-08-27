import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PreferenceDependenciesPage {
    AndroidDriver driver;
    public PreferenceDependenciesPage(AndroidDriver driver) {
        this.driver = driver;
    }

    // locators: android:id/checkbox
    public final By wifi_checkbox = AppiumBy.id("android:id/checkbox");
    public final By wifi_settings_input = AppiumBy.id("android:id/edit");
    public final By wifi_settings = AppiumBy.xpath("//android.widget.TextView[@text='WiFi settings']");


    // Method to click on the Wi-Fi checkbox
    public void clickOnWifiCheckbox() {
        driver.findElement(wifi_checkbox).click();
    }

    public void clickOnWifiSettings() {
        driver.findElement(wifi_settings).click();
    }



    // Method to write text in the Wi-Fi settings input field
    public void writeInWifiSettingsInput(String wifiName) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement input = wait.until(
                ExpectedConditions.visibilityOfElementLocated(wifi_settings_input)
        );

        input.sendKeys(wifiName);
    }

}
