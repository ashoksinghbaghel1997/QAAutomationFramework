package com.ashok.pages;

	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.support.PageFactory;

	public class LoginPagePF {

	    WebDriver driver;

	    @FindBy(id = "username")
	    WebElement txtUsername;

	    @FindBy(id = "password")
	    WebElement txtPassword;

	    @FindBy(css = "button[type='submit']")
	    WebElement btnLogin;

	    public LoginPagePF(WebDriver driver) {

	        this.driver = driver;

	        PageFactory.initElements(driver, this);
	    }

	    public void enterUsername(String username) {

	        txtUsername.sendKeys(username);
	    }

	    public void enterPassword(String password) {

	        txtPassword.sendKeys(password);
	    }

	    public void clickLogin() {

	        btnLogin.click();
	    }

	    public String getPageTitle() {

	        return driver.getTitle();
	    }
	}
