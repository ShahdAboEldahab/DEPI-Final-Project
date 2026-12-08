package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductDetailsPage {
    WebDriver driver;
    public ProductDetailsPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    private By reviewerName = By.id("name");
    private By reviewerEmail = By.id("email");
    private By reviewText = By.id("review");
    private By submitReviewButton = By.id("button-review");
    private By successMessage = By.cssSelector(".alert-success");

    // Actions
    public void enterReviewerName(String name) {
        driver.findElement(reviewerName).sendKeys(name);
    }

    public void enterReviewerEmail(String email) {
        driver.findElement(reviewerEmail).sendKeys(email);
    }

    public void enterReview(String review) {
        driver.findElement(reviewText).sendKeys(review);
    }

    public void clickSubmitReview() {
        driver.findElement(submitReviewButton).click();
    }

    public String getSuccessMessage() {
        return driver.findElement(successMessage).getText();
    }
}

