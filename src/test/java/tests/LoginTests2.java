package tests;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;

public class LoginTests2 extends BaseTest{

    @BeforeMethod
    public void setUpPages() {
        loginPage = new LoginPage(driver);
        homePage = new HomePage(driver);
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
