
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductsPage {

    WebDriver driver;
    WebDriverWait wait;

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Locators
    private By firstProduct =
            By.xpath("(//a[contains(@href,'/product_details/')])[1]");

    private By viewCartLink =
            By.xpath("//u[normalize-space()='View Cart']");

    // Get product card by ID
    private By getProductCard(int productId) {
        return By.xpath(
                "//div[contains(@class,'product-image-wrapper')]" +
                        "[.//a[contains(@href,'/product_details/" + productId + "')]]"
        );
    }

    // Actions
    public ProductDetailsPage clickOnFirstProduct() {

        WebElement product = wait.until(
                ExpectedConditions.elementToBeClickable(firstProduct)
        );

        driver.get(product.getAttribute("href"));

        return new ProductDetailsPage(driver);
    }

    // Click on a specific product
    public ProductDetailsPage clickOnViewProduct(int productId) {

        By viewProduct = By.xpath(
                "//a[contains(@href,'/product_details/" + productId + "')]"
        );

        WebElement product = wait.until(
                ExpectedConditions.presenceOfElementLocated(viewProduct)
        );

        driver.get(product.getAttribute("href"));

        return new ProductDetailsPage(driver);
    }

    // Get product name by ID
    public String getProductName(int productId) {

        WebElement card = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        getProductCard(productId)
                )
        );

        return card.findElement(
                By.cssSelector(".productinfo p")
        ).getText().trim();
    }

    // Get product price by ID
    public int getProductPrice(int productId) {

        WebElement card = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        getProductCard(productId)
                )
        );

        String price = card.findElement(
                By.cssSelector(".productinfo h2")
        ).getText();

        return Integer.parseInt(
                price.replaceAll("[^0-9]", "")
        );
    }

    // Add first product to cart
    public void addFirstProductToCart() {
        addProductToCart(1);
    }

    // Add a specific product to cart
    public void addProductToCart(int productId) {

        By addButton = By.cssSelector(
                "a.add-to-cart[data-product-id='" + productId + "']"
        );

        WebElement button = wait.until(
                ExpectedConditions.elementToBeClickable(addButton)
        );

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});",
                button
        );

        wait.until(
                ExpectedConditions.elementToBeClickable(addButton)
        ).click();

        // Wait until the Add to Cart modal appears
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(viewCartLink)
        );
    }

    // Continue shopping
    public void clickOnContinueShopping() {

        By continueButton = By.xpath(
                "//button[contains(@class,'close-modal') " +
                        "and normalize-space()='Continue Shopping']"
        );

        ClickUtil.safeClick(
                driver,
                wait.until(
                        ExpectedConditions.elementToBeClickable(continueButton)
                )
        );
    }

    // View cart
    public CartPage clickOnViewCart() {

        WebElement viewCart = wait.until(
                ExpectedConditions.elementToBeClickable(viewCartLink)
        );

        ClickUtil.safeClick(driver, viewCart);

        return new CartPage(driver);
    }
}
