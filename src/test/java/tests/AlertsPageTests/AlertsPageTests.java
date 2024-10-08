package tests.AlertsPageTests;

import io.qameta.allure.Description;
import io.qameta.allure.Step;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.AlertsPage.AlertsPage;
import tests.BaseTests.BaseTests;

public class AlertsPageTests extends BaseTests {
    private AlertsPage alertsPage;

    @BeforeMethod
    @Step("Initializing AlertsPage after configuring WebDriver")
    public void initPageObjects() {
        alertsPage = new AlertsPage(driver);
    }

    @Test
    @Description("Verifying redirection to Alerts page")
    public void testRedirectionToAlertsPage() {
        boolean isRedirected = alertsPage.isRedirectedToAlertsPage();
        Assert.assertTrue(isRedirected, "The page should redirect to the /alerts page.");
    }
}
