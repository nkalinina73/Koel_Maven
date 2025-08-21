package tests;
import io.github.bonigarcia.wdm.WebDriverManager;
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
    @BeforeClass
    @Parameters("browserName")
    public void setUp(@Optional("chrome") String browserName){
        // Setting up web drivers to different browsers
        switch (browserName){
            case "chrome":

                // Setup Chromedriver using WebDriverManager
                WebDriverManager.chromedriver().setup();
                // Create ChromeOptions
                ChromeOptions options = new ChromeOptions();
                // Disable notifications
                options.addArguments("--disable-notifications");
                // Allow remote origins (for compatibility with new Chrome versions)
                options.addArguments("--remote-allow-origins=*");
                // Add headless option for CI/CD environments (optional)
                // options.addArguments("--headless");
                driver = new ChromeDriver(options);
                break;
            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                driver = new FirefoxDriver();
                break;
            case "edge":
                WebDriverManager.edgedriver().setup();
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

        actions = new Actions(driver);
        loginPage = new LoginPage(driver);
        homePage = new HomePage(driver);
        // Adding debugging messages that will help to see where code failed
        System.out.println(">>> @BeforeMethod: Starting new test method");
        System.out.println(">>> @BeforeMethod: Current URL before navigation: " + driver.getCurrentUrl());
        driver.get(baseURL);
        System.out.println(">>> @BeforeMethod: Navigated to: " + driver.getCurrentUrl());
        System.out.println(">>> @BeforeMethod: Attempting login...");
        loginPage.performLogin();
        System.out.println(">>> @BeforeMethod: Login completed. Current URL: " + driver.getCurrentUrl());
        System.out.println(">>> @BeforeMethod: driver = " + driver);
    }

    @AfterMethod
    public void tearDown(){
        // Don't quit driver here - just clean up test data if needed
        // Clear cookies, local storage, etc.
        if (driver != null){
            driver.manage().deleteAllCookies();
        }
        // Clear local storage and session storage to ensure clean state
        try {
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("window.localStorage.clear();");
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("window.sessionStorage.clear();");
        } catch (Exception e) {
            System.out.println("Could not clear storage: " + e.getMessage());
        }
    }
    @AfterClass
    public void tearDownClass() {
        if (driver != null) {
            driver.quit();
        }
    }
}

