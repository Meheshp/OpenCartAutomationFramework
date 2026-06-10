package com.opencart.tests;

import org.testng.annotations.Test;

import com.opencart.base.BaseTest;
import com.opencart.pages.HomePage;
import com.opencart.pages.RegisterPage;
import com.opencart.utilites.RandomDataUtil;

public class RegistrationTest
extends BaseTest {

    @Test
    public void verifyRegistration() {

        HomePage home =
            new HomePage(driver);

        home.clickMyAccount();

        home.clickRegister();
        
        String email =
        		RandomDataUtil.getRandomEmail();

        RegisterPage register =
            new RegisterPage(driver);

        register.registerUser(
                "Mahesh",
                "Pradhan",
                email,
                "9876543210",
                "Test123");
    }
}