import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.net.URL;

public class BaseClass {


    // Declare the AndroidDriver as a class-level variable
    AndroidDriver driver;

    // Set up the AndroidDriver before each test method
    @BeforeMethod
    public void setUp() throws Exception {

        UiAutomator2Options options = new UiAutomator2Options();

        // Set the desired capabilities for the AndroidDriver
        options.setAutomationName("UiAutomator2");
        options.setDeviceName("emulator-5554");
        options.setPlatformName("Android");
        options.setPlatformVersion("17");
        options.setApp("Downloads\\ApiDemos-release.apk");


        // Initialize the AndroidDriver with the specified options and Appium server URL
         driver = new AndroidDriver(new URL("http://127.0.0.1:4723/"), options);

    }

    // Tear down the AndroidDriver after each test method
    @AfterMethod
    public void tearDown(){
        if (driver != null) {
            driver.quit();
        }
    }
}
