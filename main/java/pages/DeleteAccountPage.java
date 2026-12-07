package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.BrowserUtils;

public class DeleteAccountPage {
    WebDriver driver;
    public DeleteAccountPage(WebDriver driver) {

        this.driver = driver;
    }
    //locators
    private By successMessage = By.cssSelector("h2[data-qa='account-deleted']");
    //methods
    public String getSuccessMessage(){
        BrowserUtils.waitForElementPresent(driver, successMessage);
        return driver.findElement(successMessage).getText();
    }
}
