package tests;

import Functions.LoginFunctions;
import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.*;
import org.testng.asserts.SoftAssert;
import pages.HomePage;
import pages.LoginPage;
import utils.Common;
import utils.Constants;
import utils.DBHelper;

import java.sql.Timestamp;
import java.util.List;
import java.util.Map;

public class LoginTest extends BaseTest {

    private LoginPage loginPage;
    private DBHelper db;
    private LoginFunctions loginFunc;
    SoftAssert softAssert = new SoftAssert();

    @BeforeClass
    public void setUp() {
        loginPage = new LoginPage(driver);
        db = new DBHelper();
        db.connect();
        loginFunc = new LoginFunctions(db);
    }

    @Test(groups = {"regression"})
    public void testLoginCreatesLoginEntryInDB() {
        String testUser = "tomsmith";
        String testPass = "SuperSecretPassword!";
        // maybe pre-clean DB
        //db.executeUpdate("DELETE FROM login_history WHERE username = '" + testUser + "'");

        loginPage.goTo();
        loginPage.enterUsername(testUser);
        loginPage.enterPassword(testPass);
        loginPage.clickLogin();

        HomePage homePage = new HomePage(driver);
        String pageTitle = homePage.getTitle().toString();
        softAssert.assertEquals(pageTitle, Constants.HOME_PAGE_TITLE,"Home page title mismatch!");
        softAssert.assertEquals(homePage.getHomePageLogin(), Constants.HOME_PAGE_LOGIN_VERIFICATION,"Home page verification mismatch!");

        String status = "UN SUCCESS";
        if(pageTitle.equals( Constants.HOME_PAGE_TITLE)){
            status = "SUCCESS";
        }

        Timestamp currentTime = new Timestamp(System.currentTimeMillis());
        loginFunc.insertLoginHistory("tomsmith", currentTime, status);


        List<Map<String, Object>> rows = loginFunc.getByUsername(testUser);
        softAssert.assertTrue(rows.size() > 0, "Login history record not inserted");

        softAssert.assertAll();
    }

    @AfterClass
    public void tearDown() {
        // cleanup
        //db.executeUpdate("DELETE FROM login_history WHERE username = 'user_for_login'");
        db.close();
    }

}
