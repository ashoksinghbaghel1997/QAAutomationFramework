package com.ashok.tests;

	import org.testng.Assert;
	import org.testng.annotations.Test;

	import com.ashok.base.BaseClass;
	import com.ashok.pages.LoginPagePF;

	public class LoginTestPF extends BaseClass {

	    @Test
	    public void verifyLogin() {

	        driver.get("https://the-internet.herokuapp.com/login");

	        LoginPagePF loginPage =
	                new LoginPagePF(driver);

	        loginPage.enterUsername("tomsmith");

	        loginPage.enterPassword("SuperSecretPassword!");

	        loginPage.clickLogin();

	        Assert.assertEquals(
	                loginPage.getPageTitle(),
	                "The Internet");

	        System.out.println("PageFactory Login Success");
	    }
	}

