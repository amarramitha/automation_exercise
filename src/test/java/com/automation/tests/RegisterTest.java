package com.automation.tests;

import com.automation.bases.BaseTest;
import com.automation.pages.RegisterPage;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(com.automation.listeners.TestListener.class)
public class RegisterTest extends BaseTest {

    @Test(description = "Register with existing email")
    public void registerTestAlreadyExist()
    {
        RegisterPage page = new RegisterPage(driver);

        logStep("open register page");
        page.setLoginPg();

        logStep("input name");
        page.inputName("mitha");

        logStep("input email (already exist)");
        page.inputEmail("amarra@gmail.com");

        logStep("klik register button");
        page.registerBtn();

        logStep("verify error message");
        verifyTrue(page.istAlreadyRegMsg(),
                "Error message displayed as expected",
                "Expected error message not displayed"
        );

    }

    @Test(description = "Register with new account")
    public void registerTestNewUser()
    {
        RegisterPage page = new RegisterPage(driver);

        logStep("open register page");
        page.setLoginPg();

        logStep("input name");
        page.inputName("mitha");

        logStep("input email");
        page.inputEmail("mitha@gmail.com");

        logStep("klik register button");
        page.registerBtn();

        logStep("klik gender");
        page.setGender();

        logStep("input password");
        page.setPassword("mitha");

        logStep("select birthday");
        page.selectDayBirth("29");
        page.selectMonthBirth("5");
        page.selectYearBirth("2004");

        logStep("input first and last name");
        page.setRequireFirstName("amarra");
        page.setRequireLastName("mitha");

        logStep("input required data");
        page.setCompany("Personal");
        page.setAddress1("Cilegon");
        page.selectCountry("Canada");
        page.setState("statetss");
        page.setCity("canada");
        page.setZipcode("29086");
        page.setMobilenumber("06216782");

        logStep("klik create button");
        page.createBtn();

        logStep("verify success message");
        verifyTrue(page.successMsg(),
                "Success message displayed as expected",
                "Error message not displayed"
        );

    }
}
