package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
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
    protected Actions actions;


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
        if (driver == null){
            throw new RuntimeException("WebDriver is not initialized — @BeforeClass might not have run");
        }

        driver.get(baseURL);
        actions = new Actions(driver);
        loginPage = new LoginPage(driver);
        homePage = new HomePage(driver);
        System.out.println(">>> @BeforeMethod: driver = " + driver);
    }

    @AfterMethod
    public void tearDown(){
//      if (driver != null){
//          driver.quit();
      }

}

