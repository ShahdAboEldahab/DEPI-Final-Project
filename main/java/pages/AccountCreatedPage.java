package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.BrowserUtils;

public class AccountCreatedPage {
    WebDriver driver;
    public AccountCreatedPage(WebDriver driver) {
        this.driver = driver;
    }
    //locators
    private By successMessage = By.cssSelector("h2[data-qa='account-created']");
    private By continueButton = By.cssSelector("a[data-qa='continue-button']");
    //methods
    public String getSuccessMessage(){
        BrowserUtils.waitForElementPresent(driver, successMessage);
        return driver.findElement(successMessage).getText();
    }
    public HomePage clickOnContinueButton(){
        driver.findElement(continueButton).click();
        BrowserUtils.goToHomePage(driver);   // closes ad tabs and guarantees we reach the home page
        return new HomePage(driver);
    }
}
