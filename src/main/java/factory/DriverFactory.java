package factory;

import io.github.bonigarcia.wdm.WebDriverManager;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.Objects;

public class DriverFactory {
    private static DriverFactory driverFactoryInstance;
    private WebDriver driver;

    private DriverFactory() { }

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
            // Подтягиваем правильный chromedriver под окружение
            WebDriverManager.chromedriver().setup();

            ChromeOptions options = new ChromeOptions();

            // Headless по системному флагу (в CI передаём -Dheadless=true)
            boolean headless = Boolean.parseBoolean(System.getProperty("headless", "false"));
            if (headless) {
                options.addArguments("--headless=new");
                options.addArguments("--window-size=1920,1080");
                options.addArguments("--disable-gpu");
            }

            // Важные флаги для CI/контейнеров
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");

            // Уникальный профиль, чтобы избежать "user data directory is already in use"
            try {
                Path tmpProfile = Files.createTempDirectory("chrome-user-data-");
                options.addArguments("--user-data-dir=" + tmpProfile.toAbsolutePath());
            } catch (IOException ignored) { }

            driver = new ChromeDriver(options);

            // В CI maximize не нужен (в headless задаём размер), но локально не мешает
            try { driver.manage().window().maximize(); } catch (Exception ignored) {}

            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        }
        return driver;
    }

    @Step("Закрытие WebDriver")
    public void removeDriver() {
        if (Objects.nonNull(driver)) {
            try { driver.quit(); } catch (Exception ignored) {}
            driver = null;
        }
    }
}
