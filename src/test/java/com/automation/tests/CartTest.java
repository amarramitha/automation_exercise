package com.automation.tests;

import com.automation.bases.BaseTest;
import com.automation.pages.*;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Slf4j
@Listeners(com.automation.listeners.TestListener.class)
public class CartTest extends BaseTest {

    @Test(description = "Place order: Login while checkout")
    public void checkoutCart()
    {
        ProductsPage product = new ProductsPage(driver);

        logStep("click product button");
        product.clickProductBtn();

        logStep("add first product to cart");
        product.hoverAndAddToCartByIndex(0);

        logStep("continue shopping");
        product.continueShoppingBtn();

        logStep("add second product to cart");
        product.hoverAndAddToCartByIndex(1);

        logStep("click view cart");
        product.viewCart();

        CartPage cartPage = new CartPage(driver);

        logStep("Verify total calculation for product 1");

        logStep("Verify product 1");
        verifyTrue(cartPage.verifyProduct(0, "Blue Top", "Rs. 500", "1"),
                "Product 1 correct", "Product 1 incorrect");

        logStep("Verify total product 1");
        verifyTrue(cartPage.verifyTotalCorrect(0),
                "Total correct product 1", "Total incorrect product 1");

        logStep("Verify product 2");
        verifyTrue(cartPage.verifyProduct(1, "Men Tshirt", "Rs. 400", "1"),
                "Product 2 correct", "Product 2 incorrect");

        logStep("Verify total product 2");
        verifyTrue(cartPage.verifyTotalCorrect(1),
                "Total correct product 2", "Total incorrect product 2");

        logStep("Proceed to checkout");
        cartPage.proceedToCheckout();

        logStep("Click login before checkout (user have account)");
        cartPage.clickLoginFormModal();

        LoginPage login = new LoginPage(driver);

        logStep("User input login");
        login.login("amarra@gmail.com", "amarra1");

        HomePage home = new HomePage(driver);
        logStep("Click cart button");
        home.clickCartBtn();

        logStep("Proceed to checkout");
        cartPage.proceedToCheckout();

        logStep("Verify address detail is displayed");
        verifyTrue(cartPage.addressDetailIsDisplayed(),
                "address detail is displayed",
                "address detail is not displayed");

        logStep("Click payment Button");
        cartPage.clickPaymentBtn();

        PaymentPage pay = new PaymentPage(driver);

        logStep("Input detail card for payment");
        pay.inputNameCard("BRI");
        pay.inputCardNumber("1273647821");
        pay.inputCvc("353");
        pay.inputExpMonth("05");
        pay.inputExpYear("2090");

        logStep("Click pay and confirm button");
        pay.clickPayConfirmBtn();

        logStep("Verify order has been confirmed");
        verifyTrue(pay.orderIsPlayed(),
                "Order has been confirmed",
                "order failed");

        logStep("Download invoice");
        pay.clickInvoiceDownload();

        logStep("Verify invoice has been downloaded");
        verifyTrue(pay.isFileDownloaded("invoice",10),
                "Invoice downloaded successfully",
                "Invoice not downloaded");
    }

    @Test(groups = "smoke", description = "Smoke: Checkout End-to-End")
    public void checkoutSmoke() {

        ProductsPage product = new ProductsPage(driver);

        product.clickProductBtn();
        product.hoverAndAddToCartByIndex(0);
        product.continueShoppingBtn();
        product.hoverAndAddToCartByIndex(1);
        product.viewCart();

        CartPage cartPage = new CartPage(driver);

        cartPage.proceedToCheckout();
        cartPage.clickLoginFormModal();

        LoginPage login = new LoginPage(driver);
        login.login("amarra@gmail.com", "amarra1");

        HomePage home = new HomePage(driver);
        home.clickCartBtn();

        cartPage.proceedToCheckout();

        cartPage.clickPaymentBtn();

        PaymentPage pay = new PaymentPage(driver);

        pay.inputNameCard("BRI");
        pay.inputCardNumber("1273647821");
        pay.inputCvc("353");
        pay.inputExpMonth("05");
        pay.inputExpYear("2090");

        pay.clickPayConfirmBtn();

        verifyTrue(pay.orderIsPlayed(),
                "Order success",
                "Order failed");
    }

}
