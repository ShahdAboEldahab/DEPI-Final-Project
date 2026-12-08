
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductDetailsPage {

    WebDriver driver;
    WebDriverWait wait;

    public ProductDetailsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Locators

    private By reviewerName = By.id("name");
    private By reviewerEmail = By.id("email");
    private By reviewText = By.id("review");
    private By submitReviewButton = By.id("button-review");
    private By successMessage = By.cssSelector(".alert-success");

    // Product details locators
    private By unitPrice =
            By.cssSelector(".product-information span span");

    private By quantityInput =
            By.id("quantity");

    private By addToCartButton =
            By.cssSelector("button.cart");

    private By viewCartLink =
            By.xpath("//u[normalize-space()='View Cart']");

    // Get unit price
    public int getUnitPrice() {

        String price = wait.until(
                ExpectedConditions.visibilityOfElementLocated(unitPrice)
        ).getText();

        return Integer.parseInt(
                price.replaceAll("[^0-9]", "")
        );
    }

    // Insert quantity
    public void insertQuantity(int quantity) {

        WebElement input = wait.until(
                ExpectedConditions.visibilityOfElementLocated(quantityInput)
        );

        input.clear();
        input.sendKeys(String.valueOf(quantity));
    }

    // Add product to cart
    public void clickOnAddToCart() {

        wait.until(
                ExpectedConditions.elementToBeClickable(addToCartButton)
        ).click();
    }

    // Open cart after adding product
    public CartPage clickOnViewCart() {

        WebElement viewCart = wait.until(
                ExpectedConditions.elementToBeClickable(viewCartLink)
        );

        viewCart.click();

        return new CartPage(driver);
    }

    // Review Actions
    public void enterReviewerName(String name) {
        driver.findElement(reviewerName).sendKeys(name);
    }

    public void enterReviewerEmail(String email) {
        driver.findElement(reviewerEmail).sendKeys(email);
    }

    public void enterReview(String review) {
        driver.findElement(reviewText).sendKeys(review);
    }

    public void clickSubmitReview() {
        driver.findElement(submitReviewButton).click();
    }

    public String getSuccessMessage() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(successMessage)
        ).getText();
    }
}
