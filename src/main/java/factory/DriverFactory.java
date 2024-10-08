package factory;

import io.github.bonigarcia.wdm.WebDriverManager;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.Objects;
import java.util.concurrent.TimeUnit;

public class DriverFactory {
    private static DriverFactory driverFactoryInstance;
    private WebDriver driver;

    // Закрытый конструктор для реализации Singleton-паттерна
    private DriverFactory() { }

    // Метод для получения экземпляра DriverFactory (Singleton)
    public static void initializeDriverFactory() {
        if (Objects.isNull(driverFactoryInstance)) {
            driverFactoryInstance = new DriverFactory();
        }
    }

    public static DriverFactory getInstance() {
        return driverFactoryInstance;
    }

    @Step("Запуск WebDriver")
    public WebDriver getDriver() {
        if (Objects.isNull(driver)) {
            WebDriverManager.chromedriver().setup();  // Настройка драйвера с использованием WebDriverManager

            ChromeOptions options = new ChromeOptions();
            // Удаляем headless-режим, чтобы тесты запускались с видимым окном
//            options.addArguments("--headless=new");  // Или "--headless" для старой версии headless

            driver = new ChromeDriver(options);
            driver.manage().window().maximize();  // Максимизация окна браузера
            driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);  // Настройка таймаута
        }
        return driver;
    }

    @Step("Закрытие WebDriver")
    public void removeDriver() {
        if (Objects.nonNull(driver)) {
            driver.quit();
            driver = null;
        }
    }
}
