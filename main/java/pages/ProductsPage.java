package pages;

import org.openqa.selenium.WebDriver;

public class ProductsPage {
    WebDriver driver;
    public ProductsPage(WebDriver driver) {
        this.driver = driver;
    }
     // Locators
    private By firstProduct = By.xpath("(//a[contains(@href,'/product_details/')])[1]");

    // Actions
    public ProductDetailsPage clickOnFirstProduct()  {

        WebElement product = driver.findElement(
                By.xpath("(//a[contains(@href,'/product_details/')])[1]"));

        driver.get(product.getAttribute("href"));
        return new ProductDetailsPage(driver);
    }

}
