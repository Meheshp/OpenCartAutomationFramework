package com.opencart.utilites;

public class RandomDataUtil {

    public static String getRandomEmail() {

        return "mahesh"
                + System.currentTimeMillis()
                + "@gmail.com";
    }
}