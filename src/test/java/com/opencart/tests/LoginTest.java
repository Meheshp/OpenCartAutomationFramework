package com.opencart.tests;

import org.testng.annotations.Test;

import com.opencart.base.BaseTest;
import com.opencart.pages.HomePage;
import com.opencart.pages.LoginPage;

public class LoginTest
extends BaseTest {

    @Test
    public void verifyLogin() {

        HomePage home =
            new HomePage(driver);

        home.clickMyAccount();

        home.clickLogin();

        LoginPage login =
            new LoginPage(driver);

        login.login(
                "test@gmail.com",
                "Test123");
    }
}