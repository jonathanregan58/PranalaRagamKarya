package com.example.utils;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.remote.DesiredCapabilities;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;


import io.github.bonigarcia.wdm.WebDriverManager;
 
public class HelperClass {
 
     private static HelperClass helperClass;
      
        private static WebDriver driver;
        public final static int TIMEOUT = 10;
           
         private HelperClass(String browser) {
                
        	 if(browser.equals("chrome"))
        	 { 
        		 System.out.println("I am chrome");   
        	 WebDriverManager.chromedriver().setup();
        	 ChromeOptions options = new ChromeOptions();
        	 options.addArguments("--remote-allow-origins=*");
        	 DesiredCapabilities cp = new DesiredCapabilities();
        	 cp.setCapability(ChromeOptions.CAPABILITY, options);
        	 options.merge(cp);
             driver = new ChromeDriver(options);
        	 }
        	 else
        	 {   
        		WebDriverManager.edgedriver().setup();
     			driver = new EdgeDriver();
        	 }
             driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(TIMEOUT));
             driver.manage().window().maximize();
             System.out.println("Helper Class is done");
         }      
                   
        public static void openPage(String url) {
        	System.out.println("open page");
            driver.get(url);
        }
               
        public static WebDriver getDriver() {
        	System.out.println("get driver");
            return driver;              
        }
           
        public static void setUpDriver(String browser) {
            System.out.println("set up driver");   
        	helperClass = new HelperClass(browser);
         
        }
           
        public static void tearDown() {
        	
        	/*
        	System.out.println("closing");   
                
            //if(driver!=null) {
                 driver.close();
                 driver.quit();
            //}
                 System.out.println("closed");  
                
           helperClass = null;
           */
        	 if (driver != null) {
                 driver.quit();
             }
           
           
       }
        
        public static void waitForElementToBeVisible(By locator) {
       	 WebDriverWait wait = new WebDriverWait(HelperClass.getDriver(),Duration.ofSeconds(180)); 
       	 wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        }
        
        public static void waitForElementToBeClickable(By locator) {
        	 WebDriverWait wait = new WebDriverWait(HelperClass.getDriver(),Duration.ofSeconds(180)); 
        	 wait.until(ExpectedConditions.elementToBeClickable(locator));

        }


           
    }
