package investigation;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import javax.swing.*;
import java.time.Duration;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import static org.openqa.selenium.support.ui.ExpectedConditions.alertIsPresent;

@Test
public class Main {
    public static void main(String[] args) throws InterruptedException {

//        WebDriver driver = new ChromeDriver();

//test case1 findElementByText:
//        driver.get("https://demoqa.com/links");
//        WebElement inputpartialLinkText = driver.findElement(By.partialLinkText("HomeeKcnN"));
//        inputpartialLinkText.click();

//test case2 findElementByID:
//        driver.get("https://demoqa.com/links");
//        WebElement inputByID = driver.findElement(By.id("item-0"));
//        inputByID.click();

//test case3 findElementByXpath:
//        driver.get("https://demoqa.com/links");
//        WebElement inputByXpath = driver.findElement(By.xpath("//*[@id=\"item-3\"]/span"));
//        inputByXpath.click();

//test case4 Implicit waits
//        driver.get("https://demoqa.com/links");
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

//test case5 Explicit waits
//        driver.get("https://demoqa.com/links");
//        WebDriverWait wait = new WebDriverWait (driver, Duration.ofSeconds(20));
//        wait.until(d -> d.findElement(By.partialLinkText("HomeeKcnN")).isDisplayed());

//test case6 getText
//        driver.get("https://demoqa.com/links");
//        WebElement inputByXpath = driver.findElement(By.xpath("//*[@id=\"item-3\"]/span"));
//        String textFromMenuByXpath = inputByXpath.getText();
//        System.out.println(textFromMenuByXpath);

//test case7 sendKeys:
//        driver.get("https://www.google.com/");
//        WebElement rangeSliderElement = driver.findElement(By.className("gLFyf"));
//        rangeSliderElement.sendKeys("java", Keys.ENTER);

//test case8 Actions(clear, double-click, ...):
//        try {
//            driver.get("https://crossbrowsertesting.github.io/drag-and-drop.html");
//            Thread.sleep(2000);
//
//            WebElement elementDraggable = driver.findElement(By.id("draggable"));
//            WebElement elementDroppable = driver.findElement(By.id("droppable"));
//
//            Actions actions = new Actions(driver);
//            actions.moveToElement(elementDraggable).clickAndHold()
//                    .moveToElement(elementDroppable)
//                    .release()
//                    .build()
//                    .perform();
//
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        } finally {
//            Thread.sleep(2000);
//            driver.quit();
//        }

// test case9 pagination:
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//        driver.get("https://pagination.js.org/");
//
//        List<WebElement> elements = driver.findElements(By.xpath("//div[@class='data-container']/ul/li"));
//        List<WebElement> pages = driver.findElements(By.xpath("//div[@class='paginationjs-pages']/ul/li"));
//        String text = elements.get(5).getText();
//        System.out.println(text);
//
//        pages.get(2).click();
//        wait.until(ExpectedConditions.stalenessOf(elements.get(5)));
//
//        elements = driver.findElements(By.xpath("//div[@class='data-container']/ul/li"));
//        text = elements.get(5).getText();
//        System.out.println(text);

// test case10 Alerts:
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//
//        driver.get("https://the-internet.herokuapp.com/javascript_alerts");
//
//        WebElement elementAlert = driver.findElement(By.xpath("//*[@id=\"content\"]/div/ul/li[1]/button"));
//        WebElement elementConfirm = driver.findElement(By.xpath("//*[@id=\"content\"]/div/ul/li[2]/button"));
//        WebElement elementPrompt = driver.findElement(By.xpath("//*[@id=\"content\"]/div/ul/li[3]/button"));
//
//        elementAlert.click();
//
//        Alert alert = wait.until(alertIsPresent());
//        alert.accept();
//        Thread.sleep(5000);

// test case11 open new tab by window descriptor, and then we can open new link in new opened window or can close a window:
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//
//        JavascriptExecutor js = (JavascriptExecutor)driver;
//
//        driver.get("https://demoqa.com/links");
//        String window1 = driver.getWindowHandle();
//
//        js.executeScript("window.open()");
//
//        Set<String> currentWindows = driver.getWindowHandles();
//
//        String window2 = null;
//
//        for (String window : currentWindows) {
//            if(!window.equals(window1)) {
//                window2 = window;
//                break;
//            }
//        }
//
//        driver.switchTo().window(window2);
//        driver.get("https://demoqa.com");
//        driver.close();
//        driver.switchTo().window(window1);

// test case12 input file(Uploading) :
//        driver.get("https://demoqa.com/upload-download");
//        WebElement fileInput = driver.findElement(By.id("uploadFile"));
//        fileInput.sendKeys("/home/anna_liashutina/TestSeleniumAutotestStudy/src/main/res/sampleFile.jpeg");

// test case13 assertEquals and testng :
//        driver.get("https://demoqa.com");
//        String title = driver.getTitle();
//        Assert.assertEquals(title, "DEMOQA");

// test case14 login with use Page Object Model :
//        driver.get("https://demoqa.com/text-box");
//        investigation.LoginPage loginPage = new investigation.LoginPage(driver);
//        loginPage.login("testName", "test@mail.com");

// test case 15 : framework TestNG for control groups of test suits or we can use JUnit
    }
}
