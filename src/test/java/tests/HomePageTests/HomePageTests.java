package tests.HomePageTests;

import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Step;
import pages.HomePage.HomePage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import tests.BaseTests.BaseTests;
@Feature("Home Page Tests")
public class HomePageTests extends BaseTests {
    private HomePage homePage;

    @BeforeMethod
    @Step("Initializing HomePage after configuration WebDriver")
    public void initPageObjects() {
        // Инициализация HomePage после настройки WebDriver
        homePage = new HomePage(driver);
    }
    @Test
    @Description("Checking the visibility of the App block on the Home page")
    public void testAppBlockOnFirstPageIsVisible() {
        Assert.assertTrue(homePage.isAppBlockOnFirstPageVisible());
    }
}
