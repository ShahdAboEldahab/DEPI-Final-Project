package utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BrowserUtils {
    private static final Duration TIMEOUT = Duration.ofSeconds(15);
    private static final String HOME_URL = "https://www.automationexercise.com/";

    //waits
    public static void waitForElementPresent(WebDriver driver, By locator){
        new WebDriverWait(driver, TIMEOUT).until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    /**
     * The site serves Google vignette ads: clicking a link can open an ad in a new tab and
     * leave our tab on the previous page ("...#google_vignette"), so the expected navigation
     * never happens. Close every ad tab, then go to the target page directly if the click was
     * hijacked - the login session lives in the cookies, so the user stays logged in.
     */
    public static void goToIfNotThere(WebDriver driver, String targetUrl, String expectedFragment){
        closeExtraWindows(driver);
        if (!driver.getCurrentUrl().contains(expectedFragment)){
            driver.get(targetUrl);
        }
    }

    public static void closeExtraWindows(WebDriver driver){
        String mainWindow = driver.getWindowHandle();
        for (String handle : driver.getWindowHandles()){
            if (!handle.equals(mainWindow)){
                driver.switchTo().window(handle);
                driver.close();
            }
        }
        driver.switchTo().window(mainWindow);
    }

    public static void goToHomePage(WebDriver driver){
        goToIfNotThere(driver, HOME_URL, HOME_URL);   // the home url must match as a whole
    }

    public static void goToDeleteAccountPage(WebDriver driver){
        goToIfNotThere(driver, HOME_URL + "delete_account", "delete_account");
    }
}
