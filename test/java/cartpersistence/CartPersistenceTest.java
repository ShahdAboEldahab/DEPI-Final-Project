
package cartpersistence;

import base.CartBaseTest;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;

import java.util.List;

public class CartPersistenceTest extends CartBaseTest {

    // TC-036 | Login and check that cart products remain

    @Test
    public void loginAndCheckCartProductsRemain() {

        String name = "QA Cart";
        String email = "qacart" + System.currentTimeMillis() + "@gmail.com";
        String password = "Test@1234";

        boolean accountCreated = false;

        try {

            // 1. Create a new account

            SignupLoginPage signupLoginPage =
                    homepage.clickOnSignupLoginLink();

            signupLoginPage.insertSignupName(name);
            signupLoginPage.insertSignupEmail(email);

            RegistrationPage registrationPage =
                    signupLoginPage.clickOnSignupButton();

            registrationPage.selectTitle();
            registrationPage.insertPassword(password);
            registrationPage.selectBirthDate("27", "9", "2006");

            registrationPage.fillInDetails(
                    "QA",
                    "Cart",
                    "12 test st",
                    "Canada",
                    "Tronto",
                    "Tronto",
                    "12566",
                    "01284735578"
            );

            AccountCreatedPage accountCreatedPage =
                    registrationPage.clickOnCreateAccountButton();

            Assert.assertTrue(
                    accountCreatedPage.getSuccessMessage()
                            .equalsIgnoreCase("Account Created!"),
                    "Account was not created successfully"
            );

            accountCreated = true;

            // 2. Logout

            driver.get("https://www.automationexercise.com/");

            waitForPresent(By.linkText("Logout"));
            jsClick(By.linkText("Logout"));

            waitForPresent(By.linkText("Signup / Login"));

            // 3. Add products as a guest

            ProductsPage productsPage =
                    homepage.clickOnProductsLink();

            productsPage.addProductToCart(1);
            productsPage.clickOnContinueShopping();

            productsPage.addProductToCart(2);

            CartPage cartPage =
                    productsPage.clickOnViewCart();

            List<String> cartBeforeLogin =
                    cartPage.getCartSummary();

            Assert.assertEquals(
                    cartBeforeLogin.size(),
                    2,
                    "Cart should contain two products before login"
            );

            // 4. Login with the created account

            SignupLoginPage loginPage =
                    homepage.clickOnSignupLoginLink();

            loginPage.insertLoginEmail(email);
            loginPage.insertLoginPassword(password);

            loginPage.clickOnLoginButton();

            waitForPresent(
                    By.xpath("//a[contains(.,'Logged in as')]/b")
            );

            Assert.assertEquals(
                    homepage.getLoggedInUserName(),
                    name,
                    "Logged in username is incorrect"
            );

            // 5. Verify cart persistence after login

            CartPage cartAfterLogin =
                    homepage.clickOnCartLink();

            List<String> cartAfterLoginProducts =
                    cartAfterLogin.getCartSummary();

            Assert.assertEquals(
                    cartAfterLoginProducts,
                    cartBeforeLogin,
                    "Cart products were not preserved after login"
            );

        } finally {

            // 6. Cleanup: Delete the test account

            if (accountCreated) {
                deleteTestAccount(email, password);
            }
        }
    }


    // Delete the account after test execution

    private void deleteTestAccount(String email, String password) {

        driver.get("https://www.automationexercise.com/");

        if (!homepage.isUserLoggedIn()) {

            SignupLoginPage loginPage =
                    homepage.clickOnSignupLoginLink();

            loginPage.insertLoginEmail(email);
            loginPage.insertLoginPassword(password);

            loginPage.clickOnLoginButton();
        }

        if (homepage.isUserLoggedIn()) {

            waitForPresent(By.linkText("Delete Account"));

            jsClick(By.linkText("Delete Account"));
        }
    }
}
