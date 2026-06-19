package com.ashok.tests;

	import org.apache.logging.log4j.LogManager;
	import org.apache.logging.log4j.Logger;
	import org.testng.annotations.Test;

	public class LogDemo {

	    Logger log =
	            LogManager.getLogger(LogDemo.class);

	    @Test
	    public void testLogging() {
	    	
	    	System.out.println(
	    		    LogDemo.class.getClassLoader()
	    		            .getResource("log4j2.xml"));

	        log.info("Application Started");

	        log.warn("This is warning");

	        log.error("This is error");

	        log.info("Application Closed");
	        
	        
	    }
	}
