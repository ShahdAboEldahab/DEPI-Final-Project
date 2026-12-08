package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OrderConfirmationPage {
    WebDriver driver;
    WebDriverWait wait;
    public OrderConfirmationPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    //locators
    private By orderPlacedHeading = By.cssSelector("h2[data-qa='order-placed']");
    private By confirmationMessage = By.xpath("//p[contains(normalize-space(),'Congratulations')]");
    private By downloadInvoiceButton = By.xpath("//a[normalize-space()='Download Invoice']");
    private By continueButton = By.xpath("//a[@data-qa='continue-button' or normalize-space()='Continue']");
    //methods
    public String getOrderPlacedHeading(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(orderPlacedHeading)).getText();
    }
    public String getConfirmationMessage(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(confirmationMessage)).getText();
    }
    public boolean isDownloadInvoiceButtonDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(downloadInvoiceButton)).isDisplayed();
    }
    public HomePage clickOnContinueButton(){
        ClickUtil.safeClick(driver, wait.until(ExpectedConditions.elementToBeClickable(continueButton)));
        return new HomePage(driver);
    }
}
