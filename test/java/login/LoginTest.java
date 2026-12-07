package login;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.SignupLoginPage;

public class LoginTest extends BaseTest {
    @Test
    public void loginWithValidData(){
        SignupLoginPage signupLoginPage = homepage.clickOnSignupLoginLink();
        signupLoginPage.insertLoginEmail("carol.morgan2006@gmail.com");
        signupLoginPage.insertLoginPassword("carol12345");
        signupLoginPage.clickOnLoginButton();
        //validation
        Assert.assertEquals(homepage.getLoggedInUserName(), "Carol Morgan");

    }
}
