	package com.ashok.tests;

	import org.testng.annotations.Test;

	public class GroupDemo {

	    @Test(groups = {"smoke"})
	    public void loginTest() {
	        System.out.println("Login Test");
	    }

	    @Test(groups = {"regression"})
	    public void addCustomerTest() {
	        System.out.println("Add Customer Test");
	    }

	    @Test(groups = {"smoke","regression"})
	    public void logoutTest() {
	        System.out.println("Logout Test");
	    }
	}

