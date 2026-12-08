package checkout;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;

public class CheckoutTest extends BaseTest {
    @Test(description = "TC-039 Checkout after login")
    public void checkoutAfterLogin(){
        SignupLoginPage signupLoginPage = homepage.clickOnSignupLoginLink();
        signupLoginPage.insertLoginEmail("carol.morgan2006@gmail.com");
        signupLoginPage.insertLoginPassword("carol12345");
        signupLoginPage.clickOnLoginButton();
        Assert.assertEquals(homepage.getLoggedInUserName(), "Carol Morgan");
        ProductsPage productsPage = homepage.clickOnProductsLink();
        productsPage.addFirstProductToCart();
        CartPage cartPage = productsPage.clickOnViewCart();
        Assert.assertTrue(cartPage.isProductDisplayedInCart());
        CheckoutPage checkoutPage = cartPage.clickOnProceedToCheckout();
        //validations
        Assert.assertTrue(driver.getCurrentUrl().contains("/checkout"));
        Assert.assertTrue(checkoutPage.isDeliveryAddressDisplayed());
        Assert.assertTrue(checkoutPage.isBillingAddressDisplayed());
    }
}
