package pages.HomePage;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import pages.BasePage.BasePage;

public class HomePage extends BasePage {

    @FindBy(id = "app")
    private WebElement appBlock;

    public HomePage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    @Step("Check if the App block is visible on the Home Page")
    public boolean isAppBlockOnFirstPageVisible() {
        return isElementVisible(appBlock);
    }
}