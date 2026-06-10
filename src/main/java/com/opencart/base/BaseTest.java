package com.opencart.base;

// java.time.Duration;

import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;



public class BaseTest {
	
	public static WebDriver driver;

    @BeforeMethod
    public void setup() throws Exception {
    	
    	/*  ConfigReader.loadProperties();

    	    driver = DriverFactory.initDriver();

    	    driver.get(
    	       ConfigReader.getProperty("url"));
    	       */
    		
    
        driver = DriverFactory.initDriver();
        driver.get("https://naveenautomationlabs.com/opencart/");
        
		/*
		 * WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		 * 
		 * wait.until(ExpectedConditions.titleContains("Your Store"));
		 * 
		 * System.out.println(driver.getTitle());
		 */
   
    
    	    
    }

    @AfterMethod
    public void tearDown() {

        if(driver != null) {
            driver.quit();
        }
    }
		
		
}
	
	
	


