package com.ashok.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

	public class BaseClass {

	    public static WebDriver driver;

	    @BeforeClass
	    public void setup() {

	        driver = new ChromeDriver();

	        System.out.println("Browser Opened");
	    }

	    @AfterClass
	    public void tearDown() {

	        if(driver != null) {
	            driver.quit();
	        }

	        System.out.println("Browser Closed");
	    }
	}

