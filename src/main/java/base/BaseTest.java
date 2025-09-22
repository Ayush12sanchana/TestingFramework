package base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;
import utils.ConfigReader;
public class BaseTest {
    protected WebDriver driver;

    @BeforeClass
    public void beforeClass() {
        driver = DriverFactory.getDriver();
        driver.get(ConfigReader.get("baseUrl"));
    }

    @AfterClass
    public void afterClass() {
        DriverFactory.quitDriver();
    }
}
