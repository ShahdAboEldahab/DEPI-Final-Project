package registration;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;

public class RegistrationTest extends BaseTest {
    @Test
    public void registerWithValidData(){
        String name = "Carol Morgan";
        String email = "carol" + System.currentTimeMillis() + "@gmail.com";
        SignupLoginPage signupLoginPage = homepage.clickOnSignupLoginLink();
        signupLoginPage.insertSignupName(name);
        signupLoginPage.insertSignupEmail(email);
        RegistrationPage registrationPage = signupLoginPage.clickOnSignupButton();
        registrationPage.selectTitle();
        registrationPage.insertPassword("carol@123");
        registrationPage.selectBirthDate("27","9","2006");
        registrationPage.fillInDetails("Carol","Morgan","12 test st","Canada", "Tronto", "Tronto","12566","01284735578");
        AccountCreatedPage accountCreatedPage = registrationPage.clickOnCreateAccountButton();
        //validations
        Assert.assertEquals(accountCreatedPage.getSuccessMessage(), "ACCOUNT CREATED!");
        accountCreatedPage.clickOnContinueButton();
        Assert.assertEquals(homepage.getLoggedInUserName(), name);
        //clean up accounts
        DeleteAccountPage deleteAccountPage = homepage.clickOnDeleteAccountLink();
        Assert.assertEquals(deleteAccountPage.getSuccessMessage(), "ACCOUNT DELETED!");
    }
}
