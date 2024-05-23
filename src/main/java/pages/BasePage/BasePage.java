package pages.BasePage;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import utils.ConfigReader;

import java.time.Duration;

public abstract class BasePage {
    protected final WebDriver driver;
    protected final WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // Навигация к указанному полному URL
    public void navigateToFullUrl(String url) {
        driver.get(url);
    }

    // Навигация к указанному относительному URL на основе baseUrl
    public void navigateToRelativeUrl(String relativeUrl) {
        String baseUrl = ConfigReader.getProperty("baseUrl");
        driver.get(baseUrl + relativeUrl);
    }

    // Навигация к базовому URL
    public void navigateToBaseUrl() {
        String baseUrl = ConfigReader.getProperty("baseUrl");
        driver.get(baseUrl);
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public String getPageTitle() {
        return driver.getTitle();
    }

    // Взаимодействие с элементами страницы
    public void clickOnElement(WebElement element) {
        element.click();
    }

    public void enterText(WebElement element, String text) {
        element.sendKeys(text);
    }

    public String getElementText(WebElement element) {
        return element.getText();
    }

    // Ожидание и проверка видимости элементов
    protected boolean isElementVisible(WebElement element) {
        try {
            return wait.until(d -> element.isDisplayed());
        } catch (Exception e) {
            return false;
        }
    }

    protected void waitForElementVisibility(WebElement element) {
        wait.until(ExpectedConditions.visibilityOf(element));
    }

    protected void waitForElementToBeClickable(WebElement element) {
        waitForElementVisibility(element);
        wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    // Прокрутка страницы
    protected void scrollToElement(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
    }
}
