package tests.FormsPageTests.FormsSubpagesTests;

import io.qameta.allure.Description;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.FormsPage.FormsSubpages.PracticeFormPage;
import tests.BaseTests.BaseTests;

public class PracticeFormPageTests extends BaseTests {

    private PracticeFormPage practiceFormPage;

    @BeforeMethod
    @Step("Navigate to practice form page")
    public void initPageObjects() {
        practiceFormPage = new PracticeFormPage(driver);
        practiceFormPage.navigateToRelativeUrl("/automation-practice-form");
    }

    @Test
    @Description("Verify form cannot be submitted without selecting gender")
    public void testFormSubmissionWithoutGender() {
        practiceFormPage.enterFirstName("FirstNameTest");
        practiceFormPage.enterLastName("LastNameTest");
        practiceFormPage.enterUserNumber("1234567890");

        practiceFormPage.clickSubmit();

        // Проверка, что сообщение об успешной отправке не отображается
        Assert.assertFalse(practiceFormPage.isSuccessMessageDisplayed(),
                "Form should not be submitted successfully without selecting gender.");
    }

    @Test
    @Description("Verify form submitted with required fields(Name, Mobile, Gender-radio button) ")
    public void test() {
        practiceFormPage.enterFirstName("FirstNameTest");
        practiceFormPage.enterLastName("LastNameTest");
        practiceFormPage.selectGenderByText("Male");
        practiceFormPage.enterUserNumber("1234567890QW");

        practiceFormPage.clickSubmit();

        Assert.assertTrue(practiceFormPage.isModalDisplayedWithCorrectInfo(),
                "Modal window is either not displayed or does not contain the correct information.");
    }
}

