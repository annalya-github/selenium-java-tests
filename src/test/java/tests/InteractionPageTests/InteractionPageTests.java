package tests.InteractionPageTests;

import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Step;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.InteractionPage.InteractionPage;
import tests.BaseTests.BaseTests;

@Feature("Interactions Page Tests")
public class InteractionPageTests extends BaseTests {
    private InteractionPage interactionPage;

    @BeforeMethod
    @Step("Initializing InteractionPage after configuring WebDriver")
    public void initPageObjects() {
        interactionPage = new InteractionPage(driver);  // Инициализация InteractionPage
    }

    @Test
    @Description("Verifying redirection to Interactions page")
    public void testRedirectionToInteractionsPage() {
        boolean isRedirected = interactionPage.isRedirectedToInteractionsPage();
        Assert.assertTrue(isRedirected, "The page should redirect to the /interaction page.");
    }
}
