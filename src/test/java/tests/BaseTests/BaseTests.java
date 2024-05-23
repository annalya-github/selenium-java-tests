package tests.BaseTests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import pages.BasePage.BasePage;

public class BaseTests {
    protected WebDriver driver;

    @BeforeMethod
    public void setUp() {
        // Инициализация WebDriver
        driver = new ChromeDriver();
        // Навигация к базовому URL
        BasePage basePage = new BasePage(driver) {};
        basePage.navigateToBaseUrl();
    }

    @AfterMethod
    public void tearDown() {
        // Закрытие браузера после каждого теста
        if (driver != null) {
            driver.quit();
        }
    }
}