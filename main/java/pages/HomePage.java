
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.BrowserUtils;

public class HomePage {

    WebDriver driver;

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    private By signupLoginLink = By.linkText("Signup / Login");
    private By logoutLink = By.linkText("Logout");
    private By deleteAccountLink = By.linkText("Delete Account");
    private By loggedInAsName =
            By.xpath("//a[contains(.,'Logged in as')]/b");
    private By contactUsLink = By.xpath("//a[@href='/contact_us']");
    private By productsLink = By.xpath("//a[@href='/products']");
    private By cartLink = By.xpath("//a[@href='/view_cart']");

    private By newsletterEmail = By.id("susbscribe_email");
    private By subscribeButton = By.id("subscribe");
    private By successMessage = By.className("alert-success");

    // Actions
    public SignupLoginPage clickOnSignupLoginLink() {
        driver.findElement(signupLoginLink).click();
        return new SignupLoginPage(driver);
    }

    public SignupLoginPage clickOnLogoutLink() {
        driver.findElement(logoutLink).click();
        return new SignupLoginPage(driver);
    }

    public DeleteAccountPage clickOnDeleteAccountLink() {
        driver.findElement(deleteAccountLink).click();
        BrowserUtils.goToDeleteAccountPage(driver);
        return new DeleteAccountPage(driver);
    }

    public String getLoggedInUserName() {
        BrowserUtils.waitForElementPresent(driver, loggedInAsName);
        return driver.findElement(loggedInAsName).getText();
    }

    public boolean isUserLoggedIn() {
        return !driver.findElements(loggedInAsName).isEmpty();
    }

    public CartPage clickOnCartLink() {
        driver.findElement(cartLink).click();
        return new CartPage(driver);
    }

    public void enterNewsletterEmail(String email) {
        driver.findElement(newsletterEmail).sendKeys(email);
    }

    public void clickSubscribe() {
        driver.findElement(subscribeButton).click();
    }

    public String getSuccessMessage() {
        return driver.findElement(successMessage).getText();
    }

    public ContactUsPage clickOnContactUsLink() {
        driver.findElement(contactUsLink).click();
        return new ContactUsPage(driver);
    }

    public ProductsPage clickOnProductsLink() {
        driver.findElement(productsLink).click();
        return new ProductsPage(driver);
    }
}
