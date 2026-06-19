package com.ashok.pages;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
import org.testng.Assert;

	public class LoginPage {

	    WebDriver driver;

	    // Locators

	    By txtUsername = By.id("username");

	    By txtPassword = By.id("password");

	    By btnLogin = By.cssSelector("button[type='submit']");

	    // Constructor

	    public LoginPage(WebDriver driver) {

	        this.driver = driver;
	    }

	    // Actions

	    public void enterUsername(String username) {

	        driver.findElement(txtUsername).sendKeys(username);
	    }

	    public void enterPassword(String password) {

	        driver.findElement(txtPassword).sendKeys(password);
	    }

	    public void clickLogin() {

	        driver.findElement(btnLogin).click();   
	    }
	    
	    public String getPageTitle() {

	        return driver.getTitle();
	    
	 
	    }
	    
	}
