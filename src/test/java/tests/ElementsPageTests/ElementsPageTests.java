package tests.ElementsPageTests;

import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Step;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.ElementsPage.ElementsPage;
import tests.BaseTests.BaseTests;

@Feature("Elements Page Tests")
public class ElementsPageTests extends BaseTests {
    private ElementsPage elementsPage;

    @BeforeMethod
    @Step("Initializing ElementsPage after configuring WebDriver")
    public void initPageObjects() {
        elementsPage = new ElementsPage(driver);
    }

    @Test
    @Description("Verifying redirection to Elements page")
    public void testRedirectionToElementsPage() {
        boolean isRedirected = elementsPage.isRedirectedToElementsPage();
        Assert.assertTrue(isRedirected, "The page should redirect to the /elements page.");
    }
}
