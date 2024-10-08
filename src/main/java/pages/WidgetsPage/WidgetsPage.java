package pages.WidgetsPage;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import pages.BasePage.BasePage;

public class WidgetsPage extends BasePage {

    @FindBy(xpath = "//h5[text()='Widgets']")
    private WebElement widgetsMenuItem;

    public WidgetsPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    @Step("Verify redirection to Widgets page")
    public boolean isRedirectedToWidgetsPage() {
        return clickAndVerifyRedirection(widgetsMenuItem, "/widgets");
    }
}
