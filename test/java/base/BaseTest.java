package base;

import pages.HomePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BaseTest {
    public WebDriver driver;
    public HomePage homepage;
    @BeforeClass
    public void setup(){
        driver = new ChromeDriver();
        blockAds((ChromeDriver) driver);
        homepage = new HomePage(driver);
    }
    @BeforeMethod
    public void Home(){
        driver.get("https://www.automationexercise.com/");
    }
    @AfterClass
    public void closeBrowser(){
        driver.quit();
    }

    /**
     * The practice site serves Google ads: a vignette ad can open in a new tab and hijack a
     * click, and ad iframes can cover buttons and intercept clicks. Blocking the ad domains
     * keeps the tests deterministic.
     */
    private void blockAds(ChromeDriver chromeDriver){
        try {
            chromeDriver.executeCdpCommand("Network.enable", new HashMap<>());
            Map<String, Object> params = new HashMap<>();
            params.put("urls", List.of(
                    "*doubleclick.net*",
                    "*googlesyndication.com*",
                    "*googleadservices.com*",
                    "*googletagservices.com*",
                    "*googlesyndication-*",
                    "*adservice.google.com*",
                    "*adservice.google.*"
            ));
            chromeDriver.executeCdpCommand("Network.setBlockedURLs", params);
        } catch (Exception e) {
            System.out.println("WARNING: could not block ads: " + e.getMessage());
        }
    }
}
