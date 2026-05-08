package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class ProductsPage extends BasePage {


    By productBtn = By.xpath("//a[@href=\"/products\"]");
    By allProduct = By.xpath("//h2[text()='All Products']");
    By productDetail1 = By.xpath("//a[@href=\"/product_details/1\"]");
    By productInfo = By.xpath("//div[@class=\"product-information\"]");
    By productName = By.xpath("//h2[text()='Blue Top']");
    By productAvail = By.xpath("//p/b[text()='Availability:']");
    By productCondition = By.xpath("//p/b[text()='Condition:']");
    By productBrand = By.xpath("//p/b[text()='Brand:']");
    By searchProduct = By.id("search_product");
    By searchBtn = By.id("submit_search");
    By productResult = By.xpath("//div[contains(@class,'productinfo')]//p[normalize-space()!='']");

    By continueShoppingBtn = By.xpath("//button[contains(text(),'Continue Shopping')]");
    By viewCart = By.xpath("//a[@href=\"/view_cart\"]");
    By cartNotEmpty = By.id("cart_info_table");


    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public void clickProductBtn() {
        removeAdsIfPresent();
        safeClick(productBtn);
    }

    public boolean listAllProduct() {
        removeAdsIfPresent();
        return driver.findElement(allProduct).isDisplayed();
    }

    public void detailProductPage() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.elementToBeClickable(productDetail1));
        safeClick(productDetail1);
    }

    public boolean detailProduct() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(productInfo)).isDisplayed()
                && wait.until(ExpectedConditions.visibilityOfElementLocated(productName)).isDisplayed()
                && wait.until(ExpectedConditions.visibilityOfElementLocated(productAvail)).isDisplayed()
                && wait.until(ExpectedConditions.visibilityOfElementLocated(productCondition)).isDisplayed()
                && wait.until(ExpectedConditions.visibilityOfElementLocated(productBrand)).isDisplayed();
    }

    public void searchProduct(String value) {
        driver.findElement(searchProduct).sendKeys(value);
        safeClick(searchBtn);
    }

    public boolean isSearchResultCorrect(String keyword) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOfElementLocated(productResult));

        scrollToBottom();

        List<WebElement> products = driver.findElements(productResult);

        for (WebElement product : products) {
            String name = product.getText().toLowerCase().trim();

            if (name.isEmpty()) continue;

            if (!name.contains(keyword.toLowerCase())) {
                System.out.println("NOT MATCH: " + name);
                return false;
            }
        }
        return true;
    }


    public void continueShoppingBtn() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement btn = wait.until(
                ExpectedConditions.elementToBeClickable(continueShoppingBtn)
        );

        removeAdsIfPresent();
        btn.click();
        wait.until(ExpectedConditions.invisibilityOfElementLocated(
                By.className("modal-content")
        ));
    }


    public void hoverAndAddToCartByIndex(int index) {

        List<WebElement> products = driver.findElements(
                By.xpath("//div[contains(@class,'productinfo')]")
        );

        WebElement product = products.get(index);

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block:'center'});", product);

        new Actions(driver)
                .moveToElement(product)
                .pause(Duration.ofMillis(500))
                .perform();

        WebElement addToCart = product.findElement(
                By.xpath(".//a[contains(@class,'add-to-cart')]")
        );

        try {
            addToCart.click();
        } catch (Exception e) {
            ((JavascriptExecutor) driver)
                    .executeScript("arguments[0].click();", addToCart);
        }
    }

    public void viewCart() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        WebElement btn = wait.until(
                ExpectedConditions.elementToBeClickable(viewCart)
        );

        try {
            btn.click();
        } catch (Exception e) {
            ((JavascriptExecutor) driver)
                    .executeScript("arguments[0].click();", btn);
        }

        wait.until(ExpectedConditions.urlContains("view_cart"));
    }

    public boolean isCartNotEmpty()
    {
        return driver.findElement(cartNotEmpty).isDisplayed();
    }

}
