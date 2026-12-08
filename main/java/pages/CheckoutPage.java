package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

    public class CheckoutPage {
        WebDriver driver;
        WebDriverWait wait;
        public CheckoutPage(WebDriver driver) {
            this.driver = driver;
            this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        }
        //locators
        private By deliveryAddress = By.id("address_delivery");
        private By billingAddress = By.id("address_invoice");
        private By commentBox = By.cssSelector("textarea[name='message']");
        private By placeOrderButton = By.xpath("//a[normalize-space()='Place Order']");
        //methods
        public boolean isDeliveryAddressDisplayed(){
            return wait.until(ExpectedConditions.visibilityOfElementLocated(deliveryAddress)).isDisplayed();
        }
        public boolean isBillingAddressDisplayed(){
            return wait.until(ExpectedConditions.visibilityOfElementLocated(billingAddress)).isDisplayed();
        }
        public void insertComment(String comment){
            wait.until(ExpectedConditions.visibilityOfElementLocated(commentBox)).sendKeys(comment);
        }
        public PaymentPage clickOnPlaceOrderButton(){
            ClickUtil.safeClick(driver, wait.until(ExpectedConditions.elementToBeClickable(placeOrderButton)));
            return new PaymentPage(driver);
        }
    }


