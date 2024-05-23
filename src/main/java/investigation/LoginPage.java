package investigation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

// test case14 login with use Page Object Model :
public class LoginPage {

    WebDriver driver;

    WebElement userNameInput;
    WebElement userEmailInput;
    WebElement submit;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        userNameInput = driver.findElement(By.id("userName"));
        userEmailInput = driver.findElement(By.id("userEmail"));
        submit = driver.findElement(By.id("submit"));
    }

    public void login(String login, String pass) {
        userNameInput.sendKeys(login);
        userEmailInput.sendKeys(pass);
        submit.click();
    }
}
