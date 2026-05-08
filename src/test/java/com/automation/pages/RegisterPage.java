package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class RegisterPage {

    WebDriver driver;

    public RegisterPage (WebDriver driver)
    {
        this.driver = driver;
    }

    By loginPg = By.xpath("//a[@href=\"/login\"]");
    By name = By.name("name");
    By emailNew = By.xpath("//input[@data-qa=\"signup-email\"]");
    By registerBtn = By.xpath("//button[@data-qa=\"signup-button\"]");
    By alreadyRegMsg = By.xpath("//p[text() ='Email Address already exist!']");
    By gender = By.id("uniform-id_gender2");
    By password = By.id("password");
    By dayBirth = By.id("days");
    By monthBirth = By.id("months");
    By yearBirth = By.id("years");
    By requireFirstName = By.id("first_name");
    By requireLastName = By.id("last_name");
    By company = By.id("company");
    By address1 = By.id("address1");
    By country = By.id("country");
    By state = By.id("state");
    By city = By.id("city");
    By zipcode = By.id("zipcode");
    By mobilenumber = By.id("mobile_number");
    By createBtn = By.xpath("//button[@data-qa=\"create-account\"]");
    By successMsg = By.xpath("//h2[@data-qa=\"account-created\"]");

    public void setLoginPg()
    {
        driver.findElement(loginPg).click();
    }

    public void inputName(String value)
    {
        driver.findElement(name).sendKeys(value);
    }

    public void inputEmail(String value)
    {
        driver.findElement(emailNew).sendKeys(value);
    }

    public void registerBtn()
    {
        driver.findElement(registerBtn).click();
    }

    public boolean istAlreadyRegMsg()
    {
       return driver.findElement(alreadyRegMsg).isDisplayed();
    }

    public void setGender()
    {
        driver.findElement(gender).click();
    }

    public void setPassword(String value)
    {
        driver.findElement(password).sendKeys(value);
    }

    public void selectDayBirth(String value)
    {
        Select select = new Select(driver.findElement(dayBirth));
        select.selectByValue(value);
    }

    public void selectMonthBirth(String value)
    {
        Select select = new Select(driver.findElement(monthBirth));
        select.selectByValue(value);
    }

    public void selectYearBirth(String value)
    {
        Select select = new Select(driver.findElement(yearBirth));
        select.selectByValue(value);
    }

    public void setRequireFirstName(String value)
    {
        driver.findElement(requireFirstName).sendKeys(value);
    }

    public void setRequireLastName(String value)
    {
        driver.findElement(requireLastName).sendKeys(value);
    }

    public void setCompany(String value)
    {
        driver.findElement(company).sendKeys(value);
    }

    public void setAddress1(String value)
    {
        driver.findElement(address1).sendKeys(value);
    }

    public void selectCountry(String value)
    {
        Select select = new Select(driver.findElement(country));
        select.selectByValue(value);
    }

    public void setState(String value)
    {
        driver.findElement(state).sendKeys(value);
    }

    public void setCity(String value)
    {
        driver.findElement(city).sendKeys(value);
    }

    public void setZipcode(String value)
    {
        driver.findElement(zipcode).sendKeys(value);
    }

    public void setMobilenumber(String value)
    {
        driver.findElement(mobilenumber).sendKeys(value);
    }

    public void createBtn()
    {
        driver.findElement(createBtn).click();
    }

    public boolean successMsg()
    {
        return driver.findElement(successMsg).isDisplayed();
    }

}
