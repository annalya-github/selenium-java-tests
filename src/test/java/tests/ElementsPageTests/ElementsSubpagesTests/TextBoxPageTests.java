package tests.ElementsPageTests.ElementsSubpagesTests;

import io.qameta.allure.Description;
import io.qameta.allure.Step;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.ElementsPage.ElementsSubpages.TextBoxPage;
import tests.BaseTests.BaseTests;

public class TextBoxPageTests extends BaseTests {
    private TextBoxPage textBoxPage;

    @BeforeMethod
    @Step("Navigating to Text Box Page")
    public void initPageObjects() {
        textBoxPage = new TextBoxPage(driver);
        textBoxPage.navigateToRelativeUrl("/text-box");

    }

    @Test
    @Description("Verify ability to input valid text in Full Name and Email and check submission output")
    public void testInputFullNameAndEmailAndSubmission() {
        textBoxPage.enterFullName("TestName");
        textBoxPage.enterEmail("test@gmail.com");
        textBoxPage.clickSubmit();
        Assert.assertEquals(textBoxPage.getSubmittedName(), "Name:TestName",
                "The Name should be displayed correctly after submission.");
        Assert.assertEquals(textBoxPage.getSubmittedEmail(), "Email:test@gmail.com",
                "The Email should be displayed correctly after submission.");
    }

    @Test
    @Description("Verify for invalid Email and check submission output that got red border and no email output appears")
    public void testInputInvalidEmailAndSubmission() {
        textBoxPage.enterEmail("test@gmailWITOUTPOINTcom");
        textBoxPage.clickSubmit();

        Assert.assertTrue(textBoxPage.isEmailInputInvalid(), "Email input should have a red border indicating an error.");
    }
}
