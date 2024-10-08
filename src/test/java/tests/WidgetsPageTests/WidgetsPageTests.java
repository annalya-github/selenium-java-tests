package tests.WidgetsPageTests;

import io.qameta.allure.Description;
import io.qameta.allure.Step;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.WidgetsPage.WidgetsPage;
import tests.BaseTests.BaseTests;

public class WidgetsPageTests extends BaseTests {
    private WidgetsPage widgetsPage;

    @BeforeMethod
    @Step("Initializing WidgetsPage after configuring WebDriver")
    public void initPageObjects() {
        widgetsPage = new WidgetsPage(driver);
    }

    @Test
    @Description("Verifying redirection to Widgets page")
    public void testRedirectionToWidgetsPage() {
        boolean isRedirected = widgetsPage.isRedirectedToWidgetsPage();
        Assert.assertTrue(isRedirected, "The page should redirect to the /widgets page.");
    }
}
