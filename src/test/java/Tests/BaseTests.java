package Tests;

import PageObjects.*;
import Utils.BrowserSetup;
import Utils.ReadTestData;
import Utils.TakeScreenShot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.io.IOException;

public class BaseTests {
    protected WebDriver driver;
    protected HomePage homePage;
    protected LoginPage loginPage;
    protected TakeScreenShot takeSnapshot = new TakeScreenShot();
    protected ReadTestData readTestData;

    @BeforeClass
    public void setUp() {
        driver = BrowserSetup.startBrowser("chrome", "https://bash.com/");
        homePage = PageFactory.initElements(driver, HomePage.class);
        loginPage = PageFactory.initElements(driver, LoginPage.class);
        try {
            readTestData = new ReadTestData();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @AfterClass
    public void tearDown() {
        try {
            if (driver != null) {
                driver.quit();
            }
        } catch (Exception e) {
            // Optionally log the exception
        }
    }
}



