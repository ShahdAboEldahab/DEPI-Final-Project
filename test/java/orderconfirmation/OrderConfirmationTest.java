package orderconfirmation;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;

public class OrderConfirmationTest extends BaseTest {
    @Test(description = "TC-044 Check order confirmation after payment")
    public void checkOrderConfirmationAfterPayment(){
        SignupLoginPage signupLoginPage = homepage.clickOnSignupLoginLink();
        signupLoginPage.insertLoginEmail("carol.morgan2006@gmail.com");
        signupLoginPage.insertLoginPassword("carol12345");
        signupLoginPage.clickOnLoginButton();
        ProductsPage productsPage = homepage.clickOnProductsLink();
        productsPage.addFirstProductToCart();
        CartPage cartPage = productsPage.clickOnViewCart();
        CheckoutPage checkoutPage = cartPage.clickOnProceedToCheckout();
        PaymentPage paymentPage = checkoutPage.clickOnPlaceOrderButton();
        paymentPage.fillInPaymentDetails("Carol Morgan", "4111111111111111", "311", "12", "2030");
        OrderConfirmationPage orderConfirmationPage = paymentPage.clickOnPayAndConfirmOrder();
        //validations
        Assert.assertTrue(orderConfirmationPage.getOrderPlacedHeading().equalsIgnoreCase("ORDER PLACED!"));
        Assert.assertTrue(orderConfirmationPage.getConfirmationMessage().contains("Your order has been confirmed"));
        Assert.assertTrue(orderConfirmationPage.isDownloadInvoiceButtonDisplayed());
        orderConfirmationPage.clickOnContinueButton();
        Assert.assertEquals(homepage.getLoggedInUserName(), "Carol Morgan");
    }
}
