package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ContactUsPage {
 WebDriver driver;
    public ContactUsPage(WebDriver driver) {
        this.driver=driver;
    }
    private By nameField = By.name("name");
    private By emailField = By.name("email");
    private By subjectField = By.name("subject");
    private By messageField = By.name("message");
    private By uploadFileButton = By.name("upload_file");
    private By submitButton = By.name("submit");
    private By successMessage = By.cssSelector("div.status.alert.alert-success");

    // Actions
    public void enterName(String name) {
        driver.findElement(nameField).sendKeys(name);
    }

    public void enterEmail(String email) {
        driver.findElement(emailField).sendKeys(email);
    }

    public void enterSubject(String subject) {
        driver.findElement(subjectField).sendKeys(subject);
    }

    public void enterMessage(String message) {
        driver.findElement(messageField).sendKeys(message);
    }

    public void uploadFile(String filePath) {
        driver.findElement(uploadFileButton).sendKeys(filePath);
    }

    public void clickSubmit() {
        driver.findElement(submitButton).click();
    }

    public void acceptConfirmationAlert() {
        driver.switchTo().alert().accept();
    }

    public String getSuccessMessage() {
        return driver.findElement(successMessage).getText();
    }
}
