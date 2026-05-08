package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class CartPage extends BasePage{

    By cartRows = By.xpath("//tbody/tr");
    By productNameInCart = By.xpath(".//h4/a");
    By productPriceInCart = By.xpath(".//td[@class='cart_price']/p");
    By productQtyInCart = By.xpath(".//td[@class='cart_quantity']//button");
    By productTotalInCart = By.xpath(".//p[@class='cart_total_price']");
    By proceedToCheckoutBtn = By.xpath("//a[@class=\"btn btn-default check_out\"]");
    By loginFromModal = By.xpath("//div[@class='modal-content']//a[@href='/login']");
    By deliveryAddress = By.id("address_delivery");
    By billingAddress = By.id("address_invoice");
    By paymentBtn = By.xpath("//a[@href=\"/payment\"]");


    public CartPage(WebDriver driver) {
        super(driver);
    }

    public WebElement getRowByIndex(int index) {
        List<WebElement> rows = driver.findElements(cartRows);
        return rows.get(index);
    }

    public boolean cartRowIsDisplayed() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            return wait.until(ExpectedConditions.visibilityOfElementLocated(cartRows)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getProductName(int index) {
        return getRowByIndex(index)
                .findElement(productNameInCart)
                .getText();
    }

    public String getProductPrice(int index) {
        return getRowByIndex(index)
                .findElement(productPriceInCart)
                .getText();
    }

    public String getProductQty(int index) {
        return getRowByIndex(index)
                .findElement(productQtyInCart)
                .getText();
    }

    public String getProductTotal(int index) {
        return getRowByIndex(index)
                .findElement(productTotalInCart)
                .getText();
    }

    public boolean verifyTotalCorrect(int index) {

        int price = Integer.parseInt(getProductPrice(index).replaceAll("[^0-9]", ""));
        int qty = Integer.parseInt(getProductQty(index));
        int total = Integer.parseInt(getProductTotal(index).replaceAll("[^0-9]", ""));

        return total == price * qty;
    }

    public boolean verifyProduct(int index, String name, String price, String qty) {

        return getProductName(index).equals(name)
                && getProductPrice(index).equals(price)
                && getProductQty(index).equals(qty);
    }

    public void proceedToCheckout()
    {
        safeClick(proceedToCheckoutBtn);
    }

    public void clickLoginFormModal()
    {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        WebElement btn = wait.until(
                ExpectedConditions.elementToBeClickable(loginFromModal)
        );

        try {
            btn.click();
        } catch (Exception e) {
            ((JavascriptExecutor) driver)
                    .executeScript("arguments[0].click();", btn);
        }

        wait.until(ExpectedConditions.urlContains("/login"));
    }

    public boolean addressDetailIsDisplayed()
    {
        return driver.findElement(deliveryAddress).isDisplayed()
                && driver.findElement(billingAddress).isDisplayed();
    }

    public void clickPaymentBtn()
    {
        driver.findElement(paymentBtn).click();
    }


}
