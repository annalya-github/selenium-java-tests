package pages.BooksPage;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import pages.BasePage.BasePage;

public class BooksPage extends BasePage {

    public BooksPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    // В этом классе можно оставить логику для дополнительных проверок, если они появятся
}
