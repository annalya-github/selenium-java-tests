import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.get("https://demoqa.com/links");
//        test case1 findElementByText:
//        WebElement inputpartialLinkText = driver.findElement(By.partialLinkText("HomeeKcnN"));
//        inputpartialLinkText.click();

//        test case2 findElementByID:
//        WebElement inputByID = driver.findElement(By.id("item-0"));
//        inputByID.click();

//        test case3 findElementByXpath:
//        WebElement inputByXpath = driver.findElement(By.xpath("//*[@id=\"item-3\"]/span"));
//        inputByXpath.click();

//        test case4 Implicit waits
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

//        test case5 Explicit waits
//        WebDriverWait wait = new WebDriverWait (driver, Duration.ofSeconds(20));
//        wait.until(d -> d.findElement(By.partialLinkText("HomeeKcnN")).isDisplayed());

//        test case6 getText
//        WebElement inputByXpath = driver.findElement(By.xpath("//*[@id=\"item-3\"]/span"));
//        String textFromMenuByXpath = inputByXpath.getText();
//        System.out.println(textFromMenuByXpath);
    }
}
