package com.ashok.tests;

	import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
	
	
	
	@Listeners(com.ashok.listeners.MyListener.class)
	
	public class DataProviderDemo {

	    @DataProvider(name = "loginData")
	    public Object[][] getData() {

	        return new Object[][] {

	            {"admin", "admin123"},

	            {"user1", "pass1"},

	            {"user2", "pass2"},
	            
	            {"" , ""}
	        };
	    }

	    @Test(dataProvider = "loginData")
	    public void loginTest(String username,
	                          String password) {

	        System.out.println(username +
	                " | " + password);
	    }
	}
