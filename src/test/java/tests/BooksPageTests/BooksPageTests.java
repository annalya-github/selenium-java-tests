package tests.BooksPageTests;

import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.BooksPage.BooksPage;

@Feature("Book Store Application Page Tests")
public class BooksPageTests {
//
//    private WebDriver driver;
//    private BooksPage booksPage;
//
//    @BeforeMethod
//    @Step("Initializing WebDriver and BooksPage")
//    public void initPageObjects() {
//        // Инициализация WebDriver
//        driver = new ChromeDriver();
//        driver.manage().window().maximize();
//
//        // Инициализация страницы BooksPage
//        booksPage = new BooksPage(driver);
//
//        // Переход сразу на страницу https://demoqa.com/books
//        driver.get("https://demoqa.com/books");
//    }
//
//    @Test
//    @Description("Verifying that the user is on the Book Store Application page")
//    public void testNavigationToBookStorePage() {
//        // Проверяем, что URL страницы содержит '/books'
//        String currentUrl = driver.getCurrentUrl();
//        Assert.assertTrue(currentUrl.contains("/books"), "The page should redirect to the /books page.");
//    }
//
//    @AfterMethod
//    @Step("Closing WebDriver")
//    public void tearDown() {
//        if (driver != null) {
//            driver.quit();
//        }
//    }
}
