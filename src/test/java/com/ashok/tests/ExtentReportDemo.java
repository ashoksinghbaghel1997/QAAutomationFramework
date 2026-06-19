package com.ashok.tests;

	import org.testng.annotations.Test;

	import com.aventstack.extentreports.ExtentReports;
	import com.aventstack.extentreports.ExtentTest;
	import com.ashok.utilities.ExtentManager;

	public class ExtentReportDemo {

	    @Test
	    public void reportTest() {

	        ExtentReports extent =
	                ExtentManager.getReport();

	        ExtentTest test =
	                extent.createTest("Google Test");

	        test.pass("Test Passed Successfully");

	        extent.flush();
	    }
	}

