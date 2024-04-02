import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.get("https://www.google.ru/");

//        WebElement input = driver.findElement(By.xpath("//*[@id=\"APjFqb\"]"));
//        WebElement input = driver.findElement(By.cssSelector());
//        WebElement inputClassName = driver.findElement(By.className("sbct PZPZlf"));
//        WebElement inputId = driver.findElement(By.id("gb"));
        WebElement inputpartialLinkText = driver.findElement(By.partialLinkText("English"));
//        WebElement inputs = driver.findElements();
//        input.click();
//        inputClassName.click();
//        inputId.click();
        inputpartialLinkText.click();

//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

//        WebElement element = (new WebDriverWait(driver, Duration.ofSeconds(10))
//        .until())
//        WebElement input = driver.findElement(By.xpath("//*[@id=\"APjFqb\"]"));
    }
}
