package com.ashok.tests;

	import org.testng.annotations.Test;

	public class ParallelDemo {

	    @Test
	    public void test1() throws Exception {

	        System.out.println(
	                "Test1 : "
	                + Thread.currentThread().getId());

	        Thread.sleep(3000);
	    }

	    @Test
	    public void test2() throws Exception {

	        System.out.println(
	                "Test2 : "
	                + Thread.currentThread().getId());

	        Thread.sleep(3000);
	    }

	    @Test
	    public void test3() throws Exception {

	        System.out.println(
	                "Test3 : "
	                + Thread.currentThread().getId());

	        Thread.sleep(3000);
	    }
	}

