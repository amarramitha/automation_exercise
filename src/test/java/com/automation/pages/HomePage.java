package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

    By userLogged = By.xpath("//a/b");
    By logoutBtn = By.xpath("//a[@href=\"/logout\"]");
    By cartBtn = By.xpath("//li/a[@href=\"/view_cart\"]");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public boolean isLoginSuccess()
    {
        return driver.findElement(userLogged).isDisplayed();
    }

    public void logoutUser()
    {
        driver.findElement(logoutBtn).click();
    }

    public void clickCartBtn()
    {
        safeClick(cartBtn);
    }
}
