import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class HomeTests extends BaseClass {
    HomePage homePage;

    @BeforeMethod
    public void setUp() throws Exception {
        super.setUp(); // Call the setUp method from BaseClass to initialize the driver
        homePage = new HomePage(driver); // Initialize the HomePage with the driver
    }

    @Test
    public void testClickOnElementByNumber() {
        homePage.clickOnElementByNumber(9);
    }

    @AfterMethod
    public void tearDown() {
        super.tearDown(); // Call the tearDown method from BaseClass to quit the driver
    }
}
