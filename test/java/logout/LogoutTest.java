package logout;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.SignupLoginPage;

public class LogoutTest extends BaseTest {
    @Test
    public void testLogoutFromTheAccount(){
        SignupLoginPage signupLoginPage = homepage.clickOnSignupLoginLink();
        signupLoginPage.insertLoginEmail("carol.morgan2006@gmail.com");
        signupLoginPage.insertLoginPassword("carol12345");
        signupLoginPage.clickOnLoginButton();
        SignupLoginPage loginPageAfterLogout = homepage.clickOnLogoutLink();
        //validation
        Assert.assertEquals(loginPageAfterLogout.getLoginHeading(), "Login to your account");
    }
}
