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

    @Test
    public void playSongFromAllSongsList(){
        loginPage.provideEmail("natalia.kalinina@testpro.io");
        loginPage.providePassword("nkKoel24$");
        loginPage.clickSubmit();
        homePage.verifyAvatarImageIsDisplayed();
        homePage.clickAllSongsLink();
        homePage.clickTheThirdSong();
        // also should do the random song

    }

}
