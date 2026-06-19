package com.ashok.tests;

	import org.testng.Assert;
import org.testng.annotations.Test;

import com.ashok.base.BaseClass;

	public class GoogleTitleTest extends BaseClass {

	    @Test
	    public void verifyGoogleTitle() {

	        driver.get("https://www.google.com");

	        String title = driver.getTitle();

	        System.out.println("Title = " + title);

	        Assert.assertEquals(title, "Google");
	    }
	}
