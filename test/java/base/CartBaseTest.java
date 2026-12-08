
package base;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

public class CartBaseTest extends BaseTest {

    @BeforeMethod
    public void startWithEmptyCart() {
        driver.manage().deleteAllCookies();
        driver.navigate().refresh();
    }

    protected WebElement waitForPresent(By locator) {
        return new WebDriverWait(driver, Duration.ofSeconds(15))
                .until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    protected void jsClick(By locator) {
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", waitForPresent(locator));
    }
}
