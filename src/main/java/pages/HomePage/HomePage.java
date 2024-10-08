package pages.HomePage;

import io.qameta.allure.Attachment;
import io.qameta.allure.Step;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.OutputType;
import pages.BasePage.BasePage;
import utils.ScreenshotUtil;

public class HomePage extends BasePage {

    @FindBy(id = "app")  // Убедитесь, что здесь правильный ID
    private WebElement appBlock;

    public HomePage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    @Step("Check if the App block is visible on the Home Page")
    public boolean isAppBlockOnFirstPageVisible() {
        try {
            boolean isVisible = isElementVisible(appBlock);
            if (!isVisible) {
                ScreenshotUtil.saveScreenshot(driver); // Сохранение скриншота, если элемент не виден
                System.out.println("App block is not visible on the page.");
            }
            return isVisible;
        } catch (NoSuchElementException e) {
            ScreenshotUtil.saveScreenshot(driver); // Сохранение скриншота при исключении
            System.out.println("App block not found on the Home Page.");
            throw new AssertionError("App block element not found on the Home Page", e);
        }
    }
}
