package com.automation.bases;

import com.automation.listeners.TestListener;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.util.HashMap;
import java.util.Map;

public class BaseTest {

    public WebDriver driver;

    @BeforeMethod (alwaysRun = true)
    public void setup() {

        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();

        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);

        options.setExperimentalOption("prefs", prefs);
        options.addArguments("--disable-notifications");
        options.addArguments("--incognito");

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
        driver.navigate().to("https://automationexercise.com/");
    }

    @AfterMethod (alwaysRun = true)
    public void teardown()
    {
        driver.quit();
    }

    public void logStep(String message) {
        TestListener.getTest().info(message);
    }

    public void verifyTrue(boolean condition, String successMsg, String failMsg) {
        if (condition) {
            TestListener.getTest().pass(successMsg);
            Assert.assertTrue(true);
        } else {
            TestListener.getTest().fail(failMsg);
            Assert.fail(failMsg);
        }
    }

    
}
