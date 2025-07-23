package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.*;
import pages.HomePage;
import pages.LoginPage;
import java.time.Duration;
import org.testng.*;

public class BaseTest {

    protected WebDriver driver;
    protected LoginPage loginPage;
    protected HomePage homePage;
    public String baseURL = "https://qa.koel.app";


//  this is what supplies with browsers info in the XML file
    @BeforeClass //  @Parameters({"browser"})
    @Parameters("browserName")
    public void setUp(@Optional("chrome") String browserName){
        // Setting up web drivers to different browsers
        switch (browserName){
            case "chrome":

                // Create ChomeOptions
                ChromeOptions options = new ChromeOptions();
                // Disable notifications
                options.addArguments("--disable-notifications");
                // Allow remote origins (for compatibility with new Chrome versions)
                options.addArguments("--remote-allow-origins=*");

                driver = new ChromeDriver();
                break;
            case "firefox":
                driver = new FirefoxDriver();
                break;
            case "edge":
                driver = new EdgeDriver();
                break;
            default:
                throw new IllegalArgumentException("Unsupported browser: " + browserName);
        }
        driver.manage().deleteAllCookies();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @BeforeMethod
    public void open(){
        driver.get(baseURL);
        LoginPage loginPage = new LoginPage(driver);
        HomePage homePage = new HomePage(driver);
    }

    @AfterMethod
    public void tearDown(){
     // driver.quit();
    }



}

