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
    private By firstProduct = By.xpath("(//a[contains(@href,'/product_details/')])[1]");
    private By firstProductAddToCartButton = By.cssSelector("a.add-to-cart[data-product-id='1']");
    private By viewCartLink = By.xpath("//u[normalize-space()='View Cart']");

    // Actions
    public ProductDetailsPage clickOnFirstProduct()  {

        WebElement product = driver.findElement(
                By.xpath("(//a[contains(@href,'/product_details/')])[1]"));

        driver.get(product.getAttribute("href"));
        return new ProductDetailsPage(driver);
    }
    public void addFirstProductToCart(){
        WebElement button = wait.until(ExpectedConditions.presenceOfElementLocated(firstProductAddToCartButton));
        // JS click: the product card shows its button only on hover, and ads can cover it
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);
    }
    public CartPage clickOnViewCart(){
        ClickUtil.safeClick(driver, wait.until(ExpectedConditions.elementToBeClickable(viewCartLink)));
        return new CartPage(driver);
    }

}
