package pages.HomePage;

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

    public boolean isAppBlockOnFirstPageVisible() {
        return isElementVisible(appBlock);
    }
}