package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    WebDriver driver;

    public LoginPage (WebDriver driver)
    {
        this.driver = driver;
    }

    By loginPg = By.xpath("//a[@href=\"/login\"]");
    By email = By.name("email");
    By password = By.name("password");
    By loginBtn = By.xpath("//button[@data-qa=\"login-button\"]");
    By errorMsg = By.xpath("//p[text()='Your email or password is incorrect!']");
    By loginHeader = By.xpath("//div[@class=\"login-form\"]");

    public void login(String user, String pass)
    {
        driver.findElement(loginPg).click();
        driver.findElement(email).sendKeys(user);
        driver.findElement(password).sendKeys(pass);
        driver.findElement(loginBtn).click();
    }

    public boolean isErrorMsg()
    {
        return driver.findElement(errorMsg).isDisplayed();
    }

    public boolean isLoginHeaderDisplayed()
    {
        return driver.findElement(loginHeader).isDisplayed();
    }
}
