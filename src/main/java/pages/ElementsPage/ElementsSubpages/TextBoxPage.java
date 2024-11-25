package pages.ElementsPage.ElementsSubpages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.BasePage.BasePage;

import java.time.Duration;

public class TextBoxPage extends BasePage {

    @FindBy(xpath = "//input[@id='userName']")
    private WebElement fullNameInput;

    @FindBy(xpath = "//input[@id='userEmail']")
    private WebElement emailInput;

    @FindBy(xpath = "//button[@id='submit']")
    private WebElement submitButton;

    @FindBy(xpath = "//p[@id='name']")
    private WebElement outputName;

    @FindBy(xpath = "//p[@id='email']")
    private WebElement outputEmail;

    public TextBoxPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    @Step("Entering full name: {name}")
    public void enterFullName(String name) {
        fullNameInput.clear();
        fullNameInput.sendKeys(name);
    }

    @Step("Entering email: {email}")
    public void enterEmail(String email) {
        emailInput.clear();
        emailInput.sendKeys(email);
    }

    @Step("Click Submit button")
    public void clickSubmit() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement submitButton = wait.until(ExpectedConditions.elementToBeClickable(By.id("submit")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", submitButton);
        try {
            Thread.sleep(500);  // Краткая пауза может потребоваться для стабилизации страницы
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        submitButton.click();
    }

    @Step("get Submitted Name")
    public String getSubmittedName() {
        return outputName.getText();
    }
    @Step("get Submitted Email")
    public String getSubmittedEmail() {
        return outputEmail.getText();
    }

    public boolean isEmailInputInvalid() {
        String classAttribute = emailInput.getAttribute("class");
        return classAttribute.contains("field-error");
    }



}
