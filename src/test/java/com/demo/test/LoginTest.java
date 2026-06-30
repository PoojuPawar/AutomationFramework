package com.demo.test;

import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest  
{
	
	@Test
	 public void loginTest()
	 {  
		System.out.println("TestNG Test Executed");
		Assert.assertEquals("Admin", "Admin");
	 }
	

}
