package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SignupLoginPage {
    WebDriver driver;
    public SignupLoginPage(WebDriver driver) {

        this.driver = driver;
    }
    //locators
    private By loginHeading = By.cssSelector(".login-form h2");
    private By loginEmailBox = By.cssSelector("input[data-qa='login-email']");
    private By loginPasswordBox = By.cssSelector("input[data-qa='login-password']");
    private By loginButton = By.cssSelector("button[data-qa='login-button']");
    private By signupNameBox = By.cssSelector("input[data-qa='signup-name']");
    private By signupEmailBox = By.cssSelector("input[data-qa='signup-email']");
    private By signupButton = By.xpath("//button[text()='Signup']");
    //methods
    public RegistrationPage clickOnSignupButton(){
        driver.findElement(signupButton).click();
        return new RegistrationPage(driver);
    }
    public void insertLoginEmail(String email){
        driver.findElement(loginEmailBox).sendKeys(email);
    }
    public void insertLoginPassword(String password){
        driver.findElement(loginPasswordBox).sendKeys(password);
    }
    public HomePage clickOnLoginButton(){
        driver.findElement(loginButton).click();
        return new HomePage(driver);
    }
    public void insertSignupName(String name){
        driver.findElement(signupNameBox).sendKeys(name);
    }
    public void insertSignupEmail(String email){
        driver.findElement(signupEmailBox).sendKeys(email);
    }
    public String getLoginHeading(){
        return driver.findElement(loginHeading).getText();
    }

}
