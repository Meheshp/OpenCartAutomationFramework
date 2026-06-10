package com.opencart.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MyAccountPage {

    WebDriver driver;

    public MyAccountPage(WebDriver driver) {
        this.driver = driver;
    }

    By logout =
        By.linkText("Logout");

    public void clickLogout() {

        driver.findElement(logout)
              .click();
    }
}