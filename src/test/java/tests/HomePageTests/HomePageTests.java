package tests.HomePageTests;

import pages.HomePage.HomePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import tests.BaseTests.BaseTests;

public class HomePageTests extends BaseTests {
    private HomePage homePage;

    @BeforeMethod
    public void initPageObjects() {
        // Инициализация HomePage после настройки WebDriver
        homePage = new HomePage(driver);
    }
    @Test
    public void testAppBlockOnFirstPageIsVisible() {
        Assert.assertTrue(homePage.isAppBlockOnFirstPageVisible());
    }
}
