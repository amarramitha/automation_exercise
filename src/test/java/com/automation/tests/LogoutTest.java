package com.automation.tests;

import com.automation.bases.BaseTest;
import com.automation.pages.HomePage;
import com.automation.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(com.automation.listeners.TestListener.class)
public class LogoutTest extends BaseTest {

    @Test(description = "Logout Test")
    public void logoutUser(){

        LoginPage login = new LoginPage(driver);
        HomePage home = new HomePage(driver);

        logStep("Login User Test");
        login.login("amarra@gmail.com", "amarra1");

        logStep("Verify login");
        verifyTrue(home.isLoginSuccess(),
                "login success",
                "login not success");

        logStep("Click logout button");
        home.logoutUser();
        verifyTrue(login.isLoginHeaderDisplayed(),
                "success logout, navigated to login page",
                "user does not navigated to login page");

    }


}
