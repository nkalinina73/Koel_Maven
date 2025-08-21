package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage extends BasePage{

    private final WebDriverWait wait;

    public LoginPage(WebDriver givenDriver){
        super(givenDriver);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    private final By emailField = By.cssSelector("input[type='email']");
    private final By passwordField = By.cssSelector("input[type='password']");
    private final By submitBtn = By.cssSelector("button[type='submit']");

    public void provideEmail(String email){
        WebElement emailElement = wait.until(ExpectedConditions.presenceOfElementLocated(emailField));
        emailElement.clear();
        emailElement.sendKeys(email);
    }
    public void providePassword(String password){
        WebElement passwordElement = wait.until(ExpectedConditions.presenceOfElementLocated(passwordField));
        passwordElement.clear();
        passwordElement.sendKeys(password);
    }
    public void clickSubmit(){
        WebElement submitElement = wait.until(ExpectedConditions.elementToBeClickable(submitBtn));
        submitElement.click();
    }
}
