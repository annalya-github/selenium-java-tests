package pages.FormsPage.FormsSubpages;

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

import javax.xml.xpath.XPath;
import java.time.Duration;
import java.util.List;

public class PracticeFormPage extends BasePage {
    @FindBy(xpath = "//input[@id='firstName']")
    private WebElement firstNameInput;

    @FindBy(xpath = "//input[@id='lastName']")
    private WebElement lastNameInput;

    @FindBy(xpath = "//input[@id='userNumber']")
    private WebElement userNumberInput;

    @FindBy(xpath = "//button[@id='submit']")
    private WebElement submitButton;

    // Локатор для сообщения об успешной отправке
    @FindBy(xpath = "//div[contains(text(), 'Thank you for submitting')]")
    private WebElement successMessage;

    public PracticeFormPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    @Step("Entering first name: {firstname}")
    public void enterFirstName(String firstname) {
        firstNameInput.clear();
        firstNameInput.sendKeys(firstname);
    }

    @Step("Entering last name: {lastName}")
    public void enterLastName(String lastName) {
        lastNameInput.clear();
        lastNameInput.sendKeys(lastName);
    }

    @Step("Entering user number: {userNumber}")
    public void enterUserNumber(String userNumber) {
        userNumberInput.clear();
        userNumberInput.sendKeys(userNumber);
    }

    @Step("Click Submit button")
    public void clickSubmit() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", submitButton);
        wait.until(ExpectedConditions.elementToBeClickable(submitButton)).click();
    }

//    @Step("Select gender: {genderId}")
//    public void selectGender(String genderId) {
//        WebElement genderRadioButton = driver.findElement(By.id(genderId));
//        if (genderRadioButton.isDisplayed() && genderRadioButton.isEnabled() && !genderRadioButton.isSelected()) {
//            genderRadioButton.click();
//        }
//    }
@Step("Select gender: {genderText}")
public void selectGenderByText(String genderText) {
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    try {
        // Attempt to click using Selenium's click
        WebElement genderRadioButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//label[contains(.,'" + genderText + "')]/preceding-sibling::input")));
        genderRadioButton.click();
    } catch (Exception e) {
        // Fallback to JavaScript click if Selenium's click fails
        WebElement genderRadioButton = driver.findElement(By.xpath("//label[contains(.,'" + genderText + "')]/preceding-sibling::input"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", genderRadioButton);
    }
}

    @Step("Checking if success message is displayed")
    public boolean isSuccessMessageDisplayed() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            wait.until(ExpectedConditions.visibilityOf(successMessage));
            return successMessage.isDisplayed();
        } catch (Exception e) {
            return false;  // Сообщение об успешной отправке не отображается
        }
    }

    @Step("Verify the modal window appears with correct information")
    public boolean isModalDisplayedWithCorrectInfo() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            // Ожидание, пока модальное окно станет видимым
            WebElement modal = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".modal.show")));

            // Проверка заголовка модального окна
            WebElement modalTitle = modal.findElement(By.cssSelector(".modal-title"));
            boolean titleCorrect = modalTitle.getText().equals("Thanks for submitting the form");

            // Дополнительные проверки можно добавить здесь, например, проверить содержимое таблицы
            return modal.isDisplayed() && titleCorrect;
        } catch (Exception e) {
            return false;  // Модальное окно не отображается или не содержит корректную информацию
        }
    }

}
