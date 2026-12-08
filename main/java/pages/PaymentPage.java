package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PaymentPage {
    WebDriver driver;
    WebDriverWait wait;
    public PaymentPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    //locators
    private By nameOnCardBox = By.cssSelector("input[data-qa='name-on-card'], input[name='name_on_card']");
    private By cardNumberBox = By.cssSelector("input[data-qa='card-number'], input[name='card_number']");
    private By cvcBox = By.cssSelector("input[data-qa='cvc'], input[name='cvc']");
    private By expiryMonthBox = By.cssSelector("input[data-qa='expiry-month'], input[name='expiry_month']");
    private By expiryYearBox = By.cssSelector("input[data-qa='expiry-year'], input[name='expiry_year']");
    private By payButton = By.cssSelector("button[data-qa='pay-button'], button#submit");
    //methods
    public boolean isPaymentFormDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(nameOnCardBox)).isDisplayed();
    }
    public void fillInPaymentDetails(String nameOnCard, String cardNumber, String cvc, String expiryMonth, String expiryYear){
        wait.until(ExpectedConditions.visibilityOfElementLocated(nameOnCardBox)).sendKeys(nameOnCard);
        driver.findElement(cardNumberBox).sendKeys(cardNumber);
        driver.findElement(cvcBox).sendKeys(cvc);
        driver.findElement(expiryMonthBox).sendKeys(expiryMonth);
        driver.findElement(expiryYearBox).sendKeys(expiryYear);
    }
    public OrderConfirmationPage clickOnPayAndConfirmOrder(){
        ClickUtil.safeClick(driver, wait.until(ExpectedConditions.elementToBeClickable(payButton)));
        return new OrderConfirmationPage(driver);
    }
}
