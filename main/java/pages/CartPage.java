package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CartPage {
    WebDriver driver;
    WebDriverWait wait;
    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    //locators
    private By cartProductRow = By.cssSelector("tr[id^='product-']");
    private By proceedToCheckoutButton = By.xpath("//a[normalize-space()='Proceed To Checkout']");
    //methods
    public boolean isProductDisplayedInCart(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(cartProductRow)).isDisplayed();
    }
    public CheckoutPage clickOnProceedToCheckout(){
        ClickUtil.safeClick(driver, wait.until(ExpectedConditions.elementToBeClickable(proceedToCheckoutButton)));
        return new CheckoutPage(driver);
    }
}
