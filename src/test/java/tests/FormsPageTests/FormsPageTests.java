package tests.FormsPageTests;

import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Step;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.FormsPage.FormsPage;
import tests.BaseTests.BaseTests;

@Feature("Forms Page Tests")
public class FormsPageTests extends BaseTests {
    private FormsPage formsPage;

    @BeforeMethod
    @Step("Initializing FormsPage after configuring WebDriver")
    public void initPageObjects() {
        formsPage = new FormsPage(driver);
    }

    @Test
    @Description("Verifying redirection to Forms page")
    public void testRedirectionToFormsPage() {
        boolean isRedirected = formsPage.isRedirectedToFormsPage();
        Assert.assertTrue(isRedirected, "The page should redirect to the /forms page.");
    }
}
