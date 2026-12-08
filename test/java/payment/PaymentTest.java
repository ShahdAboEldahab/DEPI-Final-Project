package payment;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;

public class PaymentTest extends BaseTest {
    @Test(description = "TC-041 Submit payment with valid data")
    public void submitPaymentWithValidData(){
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
        checkoutPage.insertComment("Please deliver in the morning");
        PaymentPage paymentPage = checkoutPage.clickOnPlaceOrderButton();
        Assert.assertTrue(paymentPage.isPaymentFormDisplayed());
        paymentPage.fillInPaymentDetails("Carol Morgan", "4111111111111111", "311", "12", "2030");
        OrderConfirmationPage orderConfirmationPage = paymentPage.clickOnPayAndConfirmOrder();
        //validation
        Assert.assertTrue(orderConfirmationPage.getOrderPlacedHeading().equalsIgnoreCase("ORDER PLACED!"));
    }
}