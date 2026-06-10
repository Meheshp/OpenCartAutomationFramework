package com.opencart.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage {

    WebDriver driver;

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
    }

    By firstName =
        By.id("input-firstname");

    By lastName =
        By.id("input-lastname");

    By email =
        By.id("input-email");

    By telephone =
        By.id("input-telephone");

    By password =
        By.id("input-password");

    By confirmPassword =
        By.id("input-confirm");

    By privacyPolicy =
        By.name("agree");

    By continueBtn =
        By.xpath("//input[@value='Continue']");

    public void registerUser(
            String fName,
            String lName,
            String mail,
            String phone,
            String pass) {

        driver.findElement(firstName)
              .sendKeys(fName);

        driver.findElement(lastName)
              .sendKeys(lName);

        driver.findElement(email)
              .sendKeys(mail);

        driver.findElement(telephone)
              .sendKeys(phone);

        driver.findElement(password)
              .sendKeys(pass);

        driver.findElement(confirmPassword)
              .sendKeys(pass);

        driver.findElement(privacyPolicy)
              .click();

        driver.findElement(continueBtn)
              .click();
    }
}