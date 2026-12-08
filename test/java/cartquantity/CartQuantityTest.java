package cartquantity;

import base.CartBaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.ProductDetailsPage;
import pages.ProductsPage;

public class CartQuantityTest extends CartBaseTest {
    @DataProvider(name = "quantities")
    public Object[][] quantities(){
        return new Object[][]{{2}, {5}, {10}};
    }

    // TC-033 | Check total price after changing quantity
    @Test(dataProvider = "quantities")
    public void checkTotalPriceAfterChangingQuantity(int quantity){
        int productId = 1;   // Blue Top
        ProductsPage productsPage = homepage.clickOnProductsLink();
        ProductDetailsPage productDetailsPage = productsPage.clickOnViewProduct(productId);
        int unitPrice = productDetailsPage.getUnitPrice();
        productDetailsPage.insertQuantity(quantity);
        productDetailsPage.clickOnAddToCart();
        CartPage cartPage = productDetailsPage.clickOnViewCart();
        //validations
        Assert.assertEquals(cartPage.getProductQuantity(productId), quantity);
        Assert.assertEquals(cartPage.getProductPrice(productId), unitPrice);
        Assert.assertEquals(cartPage.getProductTotal(productId), unitPrice * quantity);
    }
}
