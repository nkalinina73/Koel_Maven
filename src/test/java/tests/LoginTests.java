package tests;

import com.google.common.hash.HashingOutputStream;
import org.testng.annotations.*;
import pages.HomePage;
import pages.LoginPage;

public class LoginTests extends BaseTest{

    @BeforeMethod
    public void setUpPages() {
        loginPage = new LoginPage(driver);
        homePage = new HomePage(driver);
    }

    @Test
    public void loginValidEmailPswd(){
        loginPage.provideEmail("natalia.kalinina@testpro.io");
        loginPage.providePassword("nkKoel24$");
        loginPage.clickSubmit();
        homePage.verifyAvatarImageIsDisplayed();

    }
    @DataProvider(name = "IncorrectLoginData")
    public Object[][] getDataFromDataProviders(){
        return new Object[][]{
                {"invalidUN@testpro.io", "invalidPaswd"},
                {"invalidUN@testpro.io", ""},
                {"", "invalidPaswd"},
                {"", ""}
        };
    }
    @Test (dataProvider = "IncorrectLoginData")
    public void loginWithInvalidCredentials(String email, String password){
        loginPage.provideEmail(email);
        loginPage.providePassword(password);
        loginPage.clickSubmit();
    }


}
