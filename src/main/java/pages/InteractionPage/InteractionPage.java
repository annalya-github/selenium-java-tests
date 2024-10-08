package pages.InteractionPage;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import pages.BasePage.BasePage;

public class InteractionPage extends BasePage {

    @FindBy(xpath = "//h5[text()='Interactions']")
    private WebElement interactionsMenuItem;

    public InteractionPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    @Step("Click on 'Interactions' item in the menu and verify redirection to the expected page demoqa.com/interaction")
    public boolean isRedirectedToInteractionsPage() {
        return clickAndVerifyRedirection(interactionsMenuItem, "/interaction");
    }
}
