package productreviews;

import base.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.ProductDetailsPage;
import pages.ProductsPage;

public class TC049_ProdctReviews extends BaseClass {
    @Test
    public void verifyProductReviewSubmission() {

        // Open Products Page
        HomePage homePage = new HomePage(driver);
        ProductsPage productsPage = homePage.clickOnProductsLink();
        driver.findElement(By.tagName("body")).sendKeys(Keys.ESCAPE);

        // Open First Product
        ProductDetailsPage productDetailsPage = productsPage.clickOnFirstProduct() ;

        // Enter Review Details
        productDetailsPage.enterReviewerName("Mariam");
        productDetailsPage.enterReviewerEmail("mariam.test@gmail.com");
        productDetailsPage.enterReview("This is an automation testing review.");
        productDetailsPage.clickSubmitReview();

        // Verify Success Message
        String actualMessage = productDetailsPage.getSuccessMessage();
        String expectedMessage = "Thank you for your review.";
        Assert.assertTrue(actualMessage.contains(expectedMessage));
    }
}
