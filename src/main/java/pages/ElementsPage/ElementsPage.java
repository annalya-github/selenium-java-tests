package pages.ElementsPage;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import pages.BasePage.BasePage;

public class ElementsPage extends BasePage {

    @FindBy(xpath = "//h5[text()='Elements']")
    private WebElement elementsMenuItem;

    public ElementsPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    @Step("Verify redirection to Elements page")
    public boolean isRedirectedToElementsPage() {
        return clickAndVerifyRedirection(elementsMenuItem, "/elements");
    }
}
