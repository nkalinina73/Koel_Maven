package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.openqa.selenium.interactions.Actions;


public class HomePage extends BasePage{

    public HomePage(WebDriver givenDriver){super(givenDriver);}

    By avatarImage = By.xpath("//div[@class='header-right']/span/a/img[@class='avatar']");
    By allSongsLink = By.xpath("//nav[@id='sidebar']//ul[@class='menu']/li/a[@class='songs']");
    By selectThirdSong = By.xpath("//table[@class='items']/tr[3]");
    By playingSongImage = By.xpath("//div[@class='wrapper']/button/div/img[@alt='Sound bars']");
    By newPlayListButton = By.xpath("//section/h1/i[@role='button']");
    By selectNewPlaylist = By.xpath("//section[@id='playlists']/nav/ul/li[normalize-space()='New Playlist']");
    By playListField = By.xpath("//section/form[@class='create']/input[@type='text']");
    By playlistName = By.xpath("//section[@id='playlistWrapper']//h1[contains(text(), 'PL4')]");
    By deletePlayListButton = By.xpath("//div[@class='song-list-controls']//button[@title='Delete this playlist']");
    By deleted_PL_Notification = By.xpath("//div[@class='alertify-logs top right']");

    public void deletedPlaylistNotification(){Assert.assertTrue(driver.findElement(deleted_PL_Notification).isDisplayed(), "DELETE notification is not displayed");}
    public void clickPlusButton(){driver.findElement(newPlayListButton).click();}
    public void clickNewPlayList(){driver.findElement(selectNewPlaylist).click();}
    public void typeNewPlayListName(String pl_name){driver.findElement(playListField).sendKeys(pl_name);}
    // Pressing ENTER key on keyboard using Actions class and .sendKeys() method
    public void pressEnterKeyAfterTyping(){actions.sendKeys(Keys.ENTER).build().perform();}
    public void verifyNewPlaylistName(){
        WebElement playlist = driver.findElement(playlistName);
        Assert.assertTrue(playlist.isDisplayed(), "PL4 is not displayed");
        System.out.println(":::::::::::::::::::::::::::::::::::::::::::::::::");
        System.out.println("Verified: Playlist with name: " + playlist.getText() + " appeared.");
        System.out.println(":::::::::::::::::::::::::::::::::::::::::::::::::");

    }
    public void clickDeletePlaylistButton(){driver.findElement(deletePlayListButton).click();}
    public void verifyAvatarImageIsDisplayed(){
        Assert.assertTrue(driver.findElement(avatarImage).isDisplayed(), " Avatar image is NOT displayed on the page!");
    }
    public void clickAllSongsLink(){driver.findElement(allSongsLink).click();}
    public void clickTheThirdSong(){driver.findElement(selectThirdSong).click();}
    public void doubleClickTheThirdSong(){
        actions.doubleClick(driver.findElement(selectThirdSong)).perform();
        // in case if I need the Right-click I should use the 'contextClick'
    }
    public void validateSongIsPlaying(){
        Assert.assertTrue(driver.findElement(playingSongImage).isDisplayed(),"Sound bar is NOT visible — song may not be playing.");
    }
}
