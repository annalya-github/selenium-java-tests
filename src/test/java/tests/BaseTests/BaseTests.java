package tests.BaseTests;

import factory.DriverFactory;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import pages.BasePage.BasePage;

public class BaseTests {
    protected WebDriver driver;

    @BeforeMethod
    @Step("Initializing WebDriver and navigating to the base URL")
    public void setUp() {
        // Инициализация DriverFactory и запуск драйвера
        DriverFactory.initializeDriverFactory();  // Инициализация DriverFactory (Singleton)
        driver = DriverFactory.getInstance().getDriver();  // Получение драйвера

        // Навигация к базовому URL через BasePage
        BasePage basePage = new BasePage(driver) {};
        basePage.navigateToBaseUrl();  // Переход на базовый URL
    }

    @AfterMethod
    @Step("Closing browser after test")
    public void tearDown() {
        // Закрытие браузера после каждого теста
        DriverFactory.getInstance().removeDriver();
    }
}
