
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class CartPage {

    WebDriver driver;
    WebDriverWait wait;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Locators
    private By cartProductRow =
            By.cssSelector("tr[id^='product-']");

    private By proceedToCheckoutButton =
            By.xpath("//a[normalize-space()='Proceed To Checkout']");

    // Get specific product row
    private By getProductRow(int productId) {
        return By.id("product-" + productId);
    }

    private WebElement getFirstProductRow() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(cartProductRow)
        );
    }

    // Check product displayed
    public boolean isProductDisplayedInCart() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(cartProductRow)
        ).isDisplayed();
    }

    // Proceed to checkout
    public CheckoutPage clickOnProceedToCheckout() {

        ClickUtil.safeClick(
                driver,
                wait.until(
                        ExpectedConditions.elementToBeClickable(proceedToCheckoutButton)
                )
        );

        return new CheckoutPage(driver);
    }

    // Get cart summary
    public List<String> getCartSummary() {

        List<WebElement> rows = driver.findElements(cartProductRow);

        List<String> products = new ArrayList<>();

        for (WebElement row : rows) {
            products.add(row.getAttribute("id"));
        }

        return products;
    }

    // Get cart size
    public int getCartSize() {
        return driver.findElements(cartProductRow).size();
    }

    // Get all product IDs
    public List<Integer> getProductIds() {

        List<Integer> productIds = new ArrayList<>();

        List<WebElement> rows = driver.findElements(cartProductRow);

        for (WebElement row : rows) {

            String id = row.getAttribute("id");

            if (id != null && id.startsWith("product-")) {

                productIds.add(
                        Integer.parseInt(id.replace("product-", ""))
                );
            }
        }

        return productIds;
    }

    // Get product name by ID
    public String getProductName(int productId) {

        WebElement row = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        getProductRow(productId)
                )
        );

        return row.findElement(
                By.cssSelector("td.cart_description h4 a")
        ).getText().trim();
    }

    // Get product price by ID
    public int getProductPrice(int productId) {

        WebElement row = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        getProductRow(productId)
                )
        );

        String price = row.findElement(
                By.cssSelector("td.cart_price p")
        ).getText();

        return Integer.parseInt(
                price.replaceAll("[^0-9]", "")
        );
    }

    // Get product quantity by ID
    public int getProductQuantity(int productId) {

        WebElement row = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        getProductRow(productId)
                )
        );

        String quantity = row.findElement(
                By.cssSelector("td.cart_quantity button")
        ).getText().trim();

        return Integer.parseInt(quantity);
    }

    // Get product total by ID
    public int getProductTotal(int productId) {

        WebElement row = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        getProductRow(productId)
                )
        );

        String total = row.findElement(
                By.cssSelector("td.cart_total p")
        ).getText();

        return Integer.parseInt(
                total.replaceAll("[^0-9]", "")
        );
    }

    // No-argument methods for compatibility with existing tests

    public String getProductName() {

        return getFirstProductRow().findElement(
                By.cssSelector("td.cart_description h4 a")
        ).getText().trim();
    }

    public int getProductPrice() {

        String price = getFirstProductRow().findElement(
                By.cssSelector("td.cart_price p")
        ).getText();

        return Integer.parseInt(
                price.replaceAll("[^0-9]", "")
        );
    }

    public int getProductQuantity() {

        String quantity = getFirstProductRow().findElement(
                By.cssSelector("td.cart_quantity button")
        ).getText().trim();

        return Integer.parseInt(quantity);
    }

    public int getProductTotal() {

        String total = getFirstProductRow().findElement(
                By.cssSelector("td.cart_total p")
        ).getText();

        return Integer.parseInt(
                total.replaceAll("[^0-9]", "")
        );
    }
}
