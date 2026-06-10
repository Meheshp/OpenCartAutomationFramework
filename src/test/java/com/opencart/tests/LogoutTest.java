package com.opencart.tests;

import org.testng.annotations.Test;

import com.opencart.base.BaseTest;
import com.opencart.pages.HomePage;
import com.opencart.pages.LoginPage;
import com.opencart.pages.MyAccountPage;

public class LogoutTest
extends BaseTest {

    @Test
    public void verifyLogout() {

        HomePage home =
                new HomePage(driver);

        home.clickMyAccount();

        home.clickLogin();

        LoginPage login =
                new LoginPage(driver);

        login.login(
                "test@gmail.com",
                "Test123");

        MyAccountPage account =
                new MyAccountPage(driver);

        account.clickLogout();
    }
}