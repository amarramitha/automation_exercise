package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.io.File;

public class PaymentPage extends BasePage{


    public PaymentPage(WebDriver driver) {
        super(driver);
    }

    By nameCard = By.name("name_on_card");
    By cardNumber = By.name("card_number");
    By cvc = By.name("cvc");
    By expiryMonth = By.name("expiry_month");
    By expiryYear = By.name("expiry_year");
    By payConfirmBtn = By.xpath("//button[@data-qa=\"pay-button\"]");
    By orderPlaced = By.xpath("//h2[@data-qa=\"order-placed\"]");
    By invoiceDownload = By.xpath("//a[@class=\"btn btn-default check_out\"]");

    public void inputNameCard(String value){
        driver.findElement(nameCard).sendKeys(value);
    }

    public void inputCardNumber(String value)
    {
        driver.findElement(cardNumber).sendKeys(value);
    }

    public void inputCvc(String value)
    {
        driver.findElement(cvc).sendKeys(value);
    }

    public void inputExpMonth(String value)
    {
        driver.findElement(expiryMonth).sendKeys(value);
    }

    public void inputExpYear(String value)
    {
        driver.findElement(expiryYear).sendKeys(value);
    }

    public void clickPayConfirmBtn()
    {
        driver.findElement(payConfirmBtn).click();
    }

    public boolean orderIsPlayed()
    {
        return driver.findElement(orderPlaced).isDisplayed();
    }

    public void clickInvoiceDownload()
    {
        driver.findElement(invoiceDownload).click();
    }

    public boolean isFileDownloaded(String fileName, int timeoutSeconds) {

        String path = System.getProperty("user.home") + "/Downloads/";
        File dir = new File(path);

        int waited = 0;

        while (waited < timeoutSeconds) {
            File[] files = dir.listFiles();

            if (files != null) {
                for (File file : files) {
                    if (file.getName().contains(fileName)) {
                        return true;
                    }
                }
            }

            try { Thread.sleep(1000); } catch (Exception e) {}
            waited++;
        }
        return false;
    }
}
