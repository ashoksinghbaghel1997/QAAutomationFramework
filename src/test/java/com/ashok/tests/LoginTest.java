package com.ashok.tests;

	import org.testng.Assert;
    import org.testng.annotations.Test;
	import com.ashok.base.BaseClass;
	import com.ashok.pages.LoginPage;
	import org.testng.annotations.Listeners;

	@Listeners(com.ashok.listeners.MyListener.class)

	public class LoginTest extends BaseClass {

	    @Test
	    public void verifyLogin() {

	        driver.get("https://the-internet.herokuapp.com/login");

	        LoginPage loginPage =
	                new LoginPage(driver);

	        loginPage.enterUsername("tomsmith");

	        loginPage.enterPassword("SuperSecretPassword!");

	        loginPage.clickLogin();

	        System.out.println("Login Executed");
	        
	        System.out.println(loginPage.getPageTitle());
	        
	        String actualtitle = loginPage.getPageTitle();
	        Assert.assertEquals(actualtitle, "The Internet");
	        //Assert.fail();
	    }
	}
