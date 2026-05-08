package com.automation.tests;

import com.automation.bases.BaseTest;
import com.automation.listeners.TestListener;
import com.automation.pages.HomePage;
import com.automation.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import java.util.logging.Logger;

@Listeners(com.automation.listeners.TestListener.class)
public class LoginTest extends BaseTest {

    @DataProvider (name = "loginData")
    public Object[][] loginData()
    {
        return new Object[][]{
                {"TC01", "Valid login","amarra@gmail.com", "amarra1", true },
                {"TC02", "Invalid login","amarra@email.com", "mit", false},
        };
    }

    @Test(dataProvider = "loginData")
    public void loginTest(String tcId, String scenario, String user, String pass, boolean expected)
    {

        LoginPage loginPage = new LoginPage(driver);

        TestListener.getTest().info("Step 1: Input username → " + user);
        TestListener.getTest().info("Step 2: Input password");
        TestListener.getTest().info("Step 3: Click login button");
        
        System.out.println("Login dengan:"+user);
        loginPage.login(user, pass);

        if (expected){
            HomePage homePage = new HomePage(driver);
            Assert.assertTrue(homePage.isLoginSuccess());
            TestListener.getTest().pass("Login Success");
        } else{

            Assert.assertTrue(loginPage.isErrorMsg());
            TestListener.getTest().pass("Login Failed");
        }

    }

    @Test(description = "Login Test", groups = "smoke")
    public void loginUser()
    {
        LoginPage login = new LoginPage(driver);
        HomePage home = new HomePage(driver);

//        logStep("Login User Test");
        login.login("amarra@gmail.com", "amarra1");

//        logStep("Verify login");
        verifyTrue(home.isLoginSuccess(),
                "login success",
                "login not success");

    }
}
