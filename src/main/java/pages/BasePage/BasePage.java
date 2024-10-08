package pages.BasePage;

import io.qameta.allure.Step;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import utils.ConfigReader;
import utils.ScreenshotUtil;

import java.time.Duration;

public abstract class BasePage {
    protected final WebDriver driver;
    protected final WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // Навигация к указанному полному URL
    @Step("Navigate to full URL: {url}")
    public void navigateToFullUrl(String url) {
        driver.get(url);
    }

    // Навигация к указанному относительному URL на основе baseUrl
    @Step("Navigate to relative URL: {relativeUrl}")
    public void navigateToRelativeUrl(String relativeUrl) {
        String baseUrl = ConfigReader.getProperty("baseUrl");
        driver.get(baseUrl + relativeUrl);
    }

    // Навигация к базовому URL

    @Step("Navigate to base URL")
    public void navigateToBaseUrl() {
        String baseUrl = ConfigReader.getProperty("baseUrl");
        driver.get(baseUrl);
    }

    @Step("Click on menu item and verify redirection to the expected page")
    public boolean clickAndVerifyRedirection(WebElement menuItem, String expectedUrlPart) {
        try {
            menuItem.click();  // Клик по элементу меню
            boolean isRedirected = driver.getCurrentUrl().contains(expectedUrlPart);  // Проверяем URL
            if (!isRedirected) {
                ScreenshotUtil.saveScreenshot(driver);  // Сохраняем скриншот, если не произошло перенаправление
                System.out.println("Failed to redirect to the " + expectedUrlPart + " page.");
            }
            return isRedirected;
        } catch (NoSuchElementException e) {
            ScreenshotUtil.saveScreenshot(driver);  // Сохраняем скриншот при исключении
            System.out.println("Menu item not found.");
            throw new AssertionError("Menu item not found", e);
        }
    }


    @Step("Get current URL")
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    @Step("Get page title")
    public String getPageTitle() {
        return driver.getTitle();
    }

    // Взаимодействие с элементами страницы
    @Step("Click on element")
    public void clickOnElement(WebElement element) {
        element.click();
    }

    @Step("Enter text: {text} into element")
    public void enterText(WebElement element, String text) {
        element.sendKeys(text);
    }

    @Step("Get text from element")
    public String getElementText(WebElement element) {
        return element.getText();
    }

    // Ожидание и проверка видимости элементов
    @Step("Check if element is visible")
    protected boolean isElementVisible(WebElement element) {
        try {
            // Ожидаем, что элемент станет видимым
            return wait.until(ExpectedConditions.visibilityOf(element)) != null;
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Wait for element visibility")
    protected void waitForElementVisibility(WebElement element) {
        wait.until(ExpectedConditions.visibilityOf(element));
    }

    @Step("Wait for element to be clickable")
    protected void waitForElementToBeClickable(WebElement element) {
        waitForElementVisibility(element);
        wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    // Прокрутка страницы
    @Step("Scroll to element")
    protected void scrollToElement(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
    }
}
