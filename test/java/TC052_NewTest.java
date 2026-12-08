package newtest;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;

public class TC052_NewTest extends BaseTest {

    @Test
    public void verifyNewsletterSubscription() {

        HomePage homePage = new HomePage(driver);

        String email = "test" + System.currentTimeMillis() + "@gmail.com";

        homePage.enterNewsletterEmail(email);

        homePage.clickSubscribe();

        String actualMessage = homePage.getSuccessMessage();

        Assert.assertTrue(
                actualMessage.contains("You have been successfully subscribed!"),
                "Newsletter subscription failed"
        );
    }

}
