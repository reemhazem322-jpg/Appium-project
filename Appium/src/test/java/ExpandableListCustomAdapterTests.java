import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ExpandableListCustomAdapterTests extends BaseClass {
    HomePage homePage;
    ViewsPage viewsPage;
    ExpandableListPage expandableListPage;
    ExpandableListCustomAdapterPage expandableListCustomAdapterPage;

    @BeforeMethod
    public void setUp() throws Exception {
        super.setUp(); // Call the setUp method from BaseClass to initialize the driver
        homePage = new HomePage(driver); // Initialize the HomePage with the driver
        viewsPage = new ViewsPage(driver); // Initialize the ViewsPage with the driver
        expandableListPage = new ExpandableListPage(driver); // Initialize the ExpandableListPage with the driver
        homePage.clickOnElementByNumber(11); // Click on "Views" element
        viewsPage.clickOnExpandableList(); // Click on "Expandable Lists" element
        expandableListPage.clickOnCustomAdapter(); // Click on "Custom Adapter" element
    }

    @Test
    public void testClickOnCustomAdapter() {
        expandableListCustomAdapterPage = new ExpandableListCustomAdapterPage(driver); // Initialize the ExpandableListCustomAdapterPage with the driver
        expandableListCustomAdapterPage.longClickOnPeopleNames(); // Perform a long click on the "People Names" element

    }

    @AfterMethod
    public void tearDown() {
        super.tearDown(); // Call the tearDown method from BaseClass to quit the driver
    }
}
