package Utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;

public class BrowserSetup {

    private static WebDriver driver = null;

    public static WebDriver startBrowser(String browserchoice,String url){

        if ("chrome".equalsIgnoreCase(browserchoice)){
            ChromeOptions chromeOptions = new ChromeOptions();
            // chromeOptions.addArguments("--remote-allow-origins"); // Removed for compatibility
            System.setProperty("webdriver.chrome.driver", "/Users/lesetja/Documents/chromedriver-mac-arm64/chromedriver");
            driver = new ChromeDriver(chromeOptions);
            driver.manage().window().maximize();
            driver.get("https://www.bash.com/");

        }else if ("firefox".equalsIgnoreCase(browserchoice)){
            WebDriverManager.firefoxdriver().setup();
            driver = new FirefoxDriver();

        }else if ("edge".equalsIgnoreCase(browserchoice)){
            WebDriverManager.edgedriver().setup();

        }else {
            WebDriverManager.iedriver().setup();
            driver = new InternetExplorerDriver();
        }

        driver.manage().window().maximize();
        driver.get(url);
        return driver;

    }

    public static void teardown(){ driver.quit(); }
}
