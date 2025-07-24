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
        loginPage.provideEmail("natalia.kalinina@testpro.io");
        loginPage.providePassword("nkKoel24$");
        loginPage.clickSubmit();
        homePage.verifyAvatarImageIsDisplayed();
        homePage.clickAllSongsLink();
        homePage.clickTheThirdSong();
        homePage.doubleClickTheThirdSong();
        homePage.validateSongIsPlaying();
        // also should do the random song

    }

    @Test(priority = 2)
    public void createDeletePlaylist(){

//        loginPage.provideEmail("natalia.kalinina@testpro.io");
//        loginPage.providePassword("nkKoel24$");
//        loginPage.clickSubmit();
        homePage.clickPlusButton();
        homePage.clickNewPlayList();
        homePage.typeNewPlayListName("PL1");
        /*homePage.clickOnPlaylist();
        homePage.clickDeleteButton();
        homePage.deletedPlaylistNotification();*/
    }

}
