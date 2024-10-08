package pages.FormsPage;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import pages.BasePage.BasePage;

public class FormsPage extends BasePage {

    @FindBy(xpath = "//h5[text()='Forms']")
    private WebElement formsMenuItem;

    public FormsPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    @Step("Verify redirection to Forms page")
    public boolean isRedirectedToFormsPage() {
        return clickAndVerifyRedirection(formsMenuItem, "/forms");
    }
}
