package factory;

//import io.github.bonigarcia.wdm.WebDriverManager;
//import io.qameta.allure.Step;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.chrome.ChromeOptions;
//import pages.Utils.PropertyFileUtils;
//import pages.Utils.UrlUtils;
//
//import java.util.Objects;
//import java.util.Properties;
//import java.util.concurrent.TimeUnit;

public class DriverFactory {
//    private static DriverFactory driverFactory;
//    private WebDriver driver;
//
//    private DriverFactory() { }
//
//    @Step("Initialize Driver Factory")
//    public static void initializeDriverFactory() {
//        if(Objects.isNull(driverFactory)) {
//            driverFactory = new DriverFactory();
//        }
//    }
//
//    public static DriverFactory getInstance() {
//        return driverFactory;
//    }
//
//    @Step("Open WebDriver")
//    public WebDriver getDriver() {
//        if(Objects.isNull(driver)) {
//            WebDriverManager.chromedriver().setup();
//
//            //added headless mode. TODO add config
//            ChromeOptions options = new ChromeOptions();
//            options.setHeadless(false);
//
//            driver = new ChromeDriver(options);
//            driver.manage().window().maximize();
//            driver.manage().timeouts().implicitlyWait(getTimeout(), TimeUnit.SECONDS);
//        }
//        return driver;
//    }
//
//    @Step("Close WebDriver")
//    public void removeDriver() {
//        if(Objects.nonNull(driver)) {
//            driver.quit();
//            driver = null;
//        }
//    }
//
//    private long getTimeout() {
//        return Long.parseLong(PropertyFileUtils.get("implicitTimeout"));
//    }
}
