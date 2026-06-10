package com.opencart.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

    WebDriver driver;

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    By myAccount =
        By.xpath("//span[text()='My Account']");

    By login =
        By.linkText("Login");

    By register =
        By.linkText("Register");

    public void clickMyAccount() {
        driver.findElement(myAccount).click();
    }

    public void clickLogin() {
        driver.findElement(login).click();
    }

    public void clickRegister() {
        driver.findElement(register).click();
    }
}