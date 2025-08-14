package tests;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;

public class FunctionalTests extends BaseTest{

    @BeforeMethod
    public void setUpPages() {

        loginPage = new LoginPage(driver);
        homePage = new HomePage(driver);
    }

    @Test(priority = 1)
    public void playSongFromAllSongsList(){
      //  login(); // Using centralized Login method from BaseTest
        homePage.verifyAvatarImageIsDisplayed();
        homePage.clickAllSongsLink();
        homePage.clickTheThirdSong();
        homePage.doubleClickTheThirdSong();
        homePage.validateSongIsPlaying();
        // also should do the random song

    }

    @Test(priority = 2)
    public void createDeletePlaylist(){
        homePage.clickPlusButton();
        homePage.clickNewPlayList();
        homePage.typeNewPlayListName("PL4");
        homePage.pressEnterKeyAfterTyping();
        homePage.verifyNewPlaylistName();
        homePage.clickDeletePlaylistButton();
        homePage.deletedPlaylistNotification();
       /*
        homePage.clickDeleteButton();
        homePage.deletedPlaylistNotification();*/
    }

}
