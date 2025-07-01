package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

public class BasePage {
    WebDriver driver;
    Actions actions;

    // create constructor of the BasePage
    public BasePage(WebDriver givenDriver){
        driver = givenDriver;
        actions = new Actions(driver);
    }


}
