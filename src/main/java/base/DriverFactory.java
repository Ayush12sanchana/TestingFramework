package base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import utils.ConfigReader;
public class DriverFactory {

    private static ThreadLocal<WebDriver> tlDriver = new ThreadLocal<>();

    public static WebDriver getDriver() {
        if (tlDriver.get() == null) {
            String browser = ConfigReader.get("browser").toLowerCase();
            switch (browser) {
                case "chrome":
                    // If using WebDriverManager
                     WebDriverManager.chromedriver().setup();
                    //System.setProperty("webdriver.chrome.driver", "path/to/chromedriver");
                    ChromeOptions options = new ChromeOptions();
                    options.addArguments("--start-maximized");
                    options.addArguments("--remote-allow-origins=*");
                    WebDriver driver = new ChromeDriver(options);
                    tlDriver.set(driver);
                    break;
                // add other browsers
                default:
                    throw new RuntimeException("Browser " + browser + " not supported");
            }
        }
        return tlDriver.get();
    }

    public static void quitDriver() {
        WebDriver driver = tlDriver.get();
        if (driver != null) {
            driver.quit();
            tlDriver.remove();
        }
    }
}
