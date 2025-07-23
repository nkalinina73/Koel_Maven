package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage{

    public HomePage(WebDriver givenDriver){super(givenDriver);}

    By avatarImage = By.xpath("//div[@class='header-right']/span/a/img[@class='avatar']");
    By allSongsLink = By.xpath("//nav[@id='sidebar']//ul[@class='menu']/li/a[@class='songs']");
    By selectThirdSong = By.xpath("//table[@class='items']/tr[3]");
    By playingSongImage = By.xpath("//button/div[@class='bars']");
    By newPlayListButton = By.xpath("//section/h1/i[@role='button']");
    By selectNewPlaylist = By.xpath("//section[@id='playlists']/nav/ul/li[text()='New Playlist']");
    By playListField = By.xpath("//section/form[@class='create']/input[@type='text']");

    public void clickPlusButton(){driver.findElement(newPlayListButton).click();}
    public void clickNewPlayList(){driver.findElement(selectNewPlaylist).click();}
    public void typeNewPlayListName(String pl_name){driver.findElement(playListField).sendKeys(pl_name);}
    public void clickOnPlayList(){}
    public void clickDeleteButton(){}
    public void deletedPlaylistNotification(){}
    public void verifyAvatarImageIsDisplayed(){driver.findElement(avatarImage).isDisplayed();}
    public void clickAllSongsLink(){driver.findElement(allSongsLink).click();}
    public void clickTheThirdSong(){driver.findElement(selectThirdSong).click();}
    public void validateSongIsPlaying(){driver.findElement(playingSongImage).isDisplayed();}
}
