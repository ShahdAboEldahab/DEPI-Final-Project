package shoppingcart;

import base.CartBaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.ProductsPage;

public class ShoppingCartTest extends CartBaseTest {
    // TC-028 | Add multiple products to cart
    @Test
    public void addMultipleProductsToCart(){
        int firstId = 1;    // Blue Top
        int secondId = 2;   // Men Tshirt
        ProductsPage productsPage = homepage.clickOnProductsLink();
        String firstName = productsPage.getProductName(firstId);
        int firstPrice = productsPage.getProductPrice(firstId);
        String secondName = productsPage.getProductName(secondId);
        int secondPrice = productsPage.getProductPrice(secondId);
        productsPage.addProductToCart(firstId);
        productsPage.clickOnContinueShopping();
        productsPage.addProductToCart(secondId);
        CartPage cartPage = productsPage.clickOnViewCart();
        //validations
        Assert.assertEquals(cartPage.getCartSize(), 2);
        Assert.assertTrue(cartPage.getProductIds().contains(firstId));
        Assert.assertTrue(cartPage.getProductIds().contains(secondId));
        Assert.assertTrue(sameName(firstName, cartPage.getProductName(firstId)),
                "Name mismatch: list='" + firstName + "' cart='" + cartPage.getProductName(firstId) + "'");
        Assert.assertEquals(cartPage.getProductPrice(firstId), firstPrice);
        Assert.assertEquals(cartPage.getProductQuantity(firstId), 1);
        Assert.assertEquals(cartPage.getProductTotal(firstId), firstPrice);
        Assert.assertTrue(sameName(secondName, cartPage.getProductName(secondId)),
                "Name mismatch: list='" + secondName + "' cart='" + cartPage.getProductName(secondId) + "'");
        Assert.assertEquals(cartPage.getProductPrice(secondId), secondPrice);
        Assert.assertEquals(cartPage.getProductQuantity(secondId), 1);
        Assert.assertEquals(cartPage.getProductTotal(secondId), secondPrice);
    }

    // بنوحّد المسافات وبنقبل إن أحد الاسمين يكون جزء من التاني
    // (نص صفحة المنتجات ممكن يكون فيه كلام زيادة ومسافات مضاعفة)
    private boolean sameName(String listName, String cartName){
        String a = listName.replaceAll("[\\s\\u00A0]+", " ").trim();
        String b = cartName.replaceAll("[\\s\\u00A0]+", " ").trim();
        return a.contains(b) || b.contains(a);
    }
}