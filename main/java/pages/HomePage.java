package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.BrowserUtils;

public class HomePage {
    WebDriver driver;
    public HomePage(WebDriver driver){
        this.driver = driver;
    }
    //locators
    private By signupLoginLink = By.linkText("Signup / Login");
    private By logoutLink = By.linkText("Logout");
    private By deleteAccountLink = By.linkText("Delete Account");
    private By loggedInAsName = By.xpath("//a[contains(.,'Logged in as')]/b");

    //actions
    public SignupLoginPage clickOnSignupLoginLink(){
        driver.findElement(signupLoginLink).click();
        return new SignupLoginPage(driver);
    }
    public SignupLoginPage clickOnLogoutLink(){
        driver.findElement(logoutLink).click();
        return new SignupLoginPage(driver);   // logout takes you back to the Signup/Login page
    }
    public DeleteAccountPage clickOnDeleteAccountLink(){
        driver.findElement(deleteAccountLink).click();
        BrowserUtils.goToDeleteAccountPage(driver);   // closes ad tabs and guarantees we reach the delete page
        return new DeleteAccountPage(driver);
    }
    public String getLoggedInUserName(){
        BrowserUtils.waitForElementPresent(driver, loggedInAsName);
        return driver.findElement(loggedInAsName).getText();
    }
}