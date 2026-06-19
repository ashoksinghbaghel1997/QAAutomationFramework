package com.ashok.tests;

	import org.testng.annotations.Test;

	import com.ashok.utilities.ConfigReader;

	public class ConfigReaderTest {

	    @Test
	    public void readConfig() {

	        System.out.println(ConfigReader.getProperty("browser"));
	        System.out.println(ConfigReader.getProperty("url"));
	    }
	}
