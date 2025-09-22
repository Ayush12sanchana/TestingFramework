package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.Common;

public class HomePage {
    private WebDriver driver;
    private By homePageVerificationMsg = By.xpath("//div[@id='flash']");


    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public String getTitle() {
        Common.waitForElementVisible(driver,homePageVerificationMsg);
        return driver.getTitle();
    }

    public String getText(By webElement){
        Common.waitForElementVisible(driver,webElement);
        return driver.findElement(webElement).getText();
        //return flash.getText().replace("×", "").trim();
    }

    public String getHomePageLogin() {
        Common.waitForElementVisible(driver,homePageVerificationMsg);
        String fullText = getText(homePageVerificationMsg);
        return fullText.replace("×", "").trim();
    }
}
