package pages.AlertsPage;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import pages.BasePage.BasePage;

public class AlertsPage extends BasePage {

    @FindBy(xpath = "//h5[text()='Alerts, Frame & Windows']")
    private WebElement alertsMenuItem;

    public AlertsPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    @Step("Verify redirection to Alerts page")
    public boolean isRedirectedToAlertsPage() {
        return clickAndVerifyRedirection(alertsMenuItem, "/alertsWindows");
    }
}
