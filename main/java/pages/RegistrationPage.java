package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class RegistrationPage {
    WebDriver driver;
    public RegistrationPage(WebDriver driver) {

        this.driver = driver;
    }
    //locators
    private By title = By.id("id_gender2");
    private By passwordBox = By.cssSelector("input[data-qa='password']");
    private By daysList = By.cssSelector("select[data-qa='days']");
    private By monthsList = By.cssSelector("select[data-qa='months']");
    private By yearsList = By.cssSelector("select[data-qa='years']");
    private By firstNameBox = By.cssSelector("input[data-qa='first_name']");
    private By lastNameBox = By.cssSelector("input[data-qa='last_name']");
    private By addressBox = By.cssSelector("input[data-qa='address']");
    private By countryList = By.cssSelector("select[data-qa='country']");
    private By stateBox = By.cssSelector("input[data-qa='state']");
    private By cityBox = By.cssSelector("input[data-qa='city']");
    private By zipcodeBox = By.cssSelector("input[data-qa='zipcode']");
    private By mobileBox = By.cssSelector("input[data-qa='mobile_number']");
    private By createAccountButton = By.cssSelector("button[data-qa='create-account']");
    //methods
    public void selectTitle(){
        driver.findElement(title).click();
    }
    public void insertPassword(String password){
        driver.findElement(passwordBox).sendKeys(password);
    }
    public void selectBirthDate(String day,String month,String year){
        new Select(driver.findElement(daysList)).selectByValue(day);
        new Select(driver.findElement(monthsList)).selectByValue(month);
        new Select(driver.findElement(yearsList)).selectByValue(year);
    }
    public void fillInDetails(String firstName,String lastName,String address,String country,String state,String city,String zipcode, String mobile){
        driver.findElement(firstNameBox).sendKeys(firstName);
        driver.findElement(lastNameBox).sendKeys(lastName);
        driver.findElement(addressBox).sendKeys(address);
        new Select(driver.findElement(countryList)).selectByVisibleText(country);
        driver.findElement(stateBox).sendKeys(state);
        driver.findElement(cityBox).sendKeys(city);
        driver.findElement(zipcodeBox).sendKeys(zipcode);
        driver.findElement(mobileBox).sendKeys(mobile);
    }
    public AccountCreatedPage clickOnCreateAccountButton(){
        driver.findElement(createAccountButton).click();
        return new AccountCreatedPage(driver);
    }
}
