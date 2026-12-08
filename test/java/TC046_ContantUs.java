package contactus;

import base.BaseClass;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ContactUsPage;
import pages.HomePage;

public class TC046_ContantUs extends BaseClass {
    @Test
    public void verifyContactUsFormSubmission() {

        HomePage homePage = new HomePage(driver);
        ContactUsPage contactUsPage = homePage.clickOnContactUsLink();

        // Fill Contact Us Form
        contactUsPage.enterName("Mariam");
        contactUsPage.enterEmail("mariam.test@gmail.com");
        contactUsPage.enterSubject("Testing Contact Us Form");
        contactUsPage.enterMessage("This is an automation testing message.");
        contactUsPage.clickSubmit();
        contactUsPage.acceptConfirmationAlert();

        // Verify Success Message
        String actualMessage = contactUsPage.getSuccessMessage();
        String expectedMessage = "Success! Your details have been submitted successfully.";
        Assert.assertTrue(actualMessage.contains(expectedMessage));
    }
}
