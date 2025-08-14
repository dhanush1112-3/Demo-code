package org.org.in;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import net.bytebuddy.dynamic.loading.ClassInjector.UsingReflection.System;

public class TestNGNew {
  
	WebDriver driver=new ChromeDriver();
	
	@BeforeClass
	public void setUp()  {
		System.out.println("opening a browser");
		driver.get("https://www.facebook.com");
	}
	@Test
	private void logintest() {
			System.out.println("Running login");
			driver.findElement(By.xpath("//input[@type='text']")).sendKeys("7548840307");
			driver.findElement(By.xpath("//input[@type='password']")).sendKeys("11122001");
			
			
	}
	@Test
	private void logouttest() {
			System.out.println("Running logout");
			driver.findElement(By.xpath("//button[@type='submit']")).click();
	}
	@AfterClass
	private void cleanup() {
	driver.close();
		
	}
}
	

