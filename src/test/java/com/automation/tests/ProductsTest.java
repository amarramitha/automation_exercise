package com.automation.tests;

import com.automation.bases.BaseTest;
import com.automation.pages.CartPage;
import com.automation.pages.ProductsPage;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Slf4j
@Listeners(com.automation.listeners.TestListener.class)
public class ProductsTest extends BaseTest {

    @Test(description = "Verify Product List and Product Detail Page")
    public void productAndProductDetailPage()
    {
        ProductsPage product = new ProductsPage(driver);

        logStep("click product button");
        product.clickProductBtn();

        logStep("verify list product");
        verifyTrue(product.listAllProduct(),
                "All product list displayed",
                "All product list not displayed");

        logStep("click detail produk 1");
        product.detailProductPage();

        logStep("verify detail produk");
        verifyTrue(product.detailProduct(),
                "Detail product displayed",
                "Detail product not displayed");
    }

    @Test(description = "search product")
    public void searchProduct()
    {
        ProductsPage product = new ProductsPage(driver);

        logStep("click product button");
        product.clickProductBtn();

        logStep("verify list product");
        verifyTrue(product.listAllProduct(),
                "All product list displayed",
                "All product list not displayed");

        logStep("search product 'dress'");
        product.searchProduct("dress");

        logStep("Verify search result");

        verifyTrue(
                product.isSearchResultCorrect("dress"),
                "All products match search",
                "Some products do not match search"
        );

    }

    @Test(description = "Add Product To Cart", groups = "smoke")
    public void addProductToCart()
    {
        ProductsPage product = new ProductsPage(driver);
        CartPage cart = new CartPage(driver);
        product.clickProductBtn();
        product.hoverAndAddToCartByIndex(0);
        product.continueShoppingBtn();
        product.hoverAndAddToCartByIndex(1);
        product.viewCart();
        product.viewCart();
        verifyTrue(cart.cartRowIsDisplayed(),
                "Product successfully added to cart",
                "Cart is empty");

//        CartPage cartPage = new CartPage(driver);

//        logStep("Verify total calculation for product 1");
//
//        logStep("Verify product 1");
//        verifyTrue(cartPage.verifyProduct(0, "Blue Top", "Rs. 500", "1"),
//                "Product 1 correct", "Product 1 incorrect");
//
//        logStep("Verify total product 1");
//        verifyTrue(cartPage.verifyTotalCorrect(0),
//                "Total correct product 1", "Total incorrect product 1");
//
//        logStep("Verify product 2");
//        verifyTrue(cartPage.verifyProduct(1, "Men Tshirt", "Rs. 400", "1"),
//                "Product 2 correct", "Product 2 incorrect");
//
//        logStep("Verify total product 2");
//        verifyTrue(cartPage.verifyTotalCorrect(1),
//                "Total correct product 2", "Total incorrect product 2");
    }

}
