package com.opencart.utilites;

import java.io.File;

import org.apache.commons.io.FileUtils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import com.opencart.base.BaseTest;

public class ScreenshotUtil {

    public static String captureScreenshot(
            String testName) {

        try {

            TakesScreenshot ts =
                    (TakesScreenshot)
                    BaseTest.driver;

            File src =
                    ts.getScreenshotAs(
                    OutputType.FILE);

            String path =
            		"screenshots/"
            				+ testName
            				+ "_"
            				+ System.currentTimeMillis()
            				+ ".png";

            File dest =
                    new File(path);

            FileUtils.copyFile(src,dest);

            return path;

        } catch(Exception e) {

            e.printStackTrace();
        }

        return null;
    }
}