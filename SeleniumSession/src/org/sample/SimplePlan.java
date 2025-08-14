package org.sample;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class SimplePlan {

	public static void main(String[] args) {
		
		WebDriver driver =new ChromeDriver();
		driver.get("https://www.facebook.com/");
		
		driver.manage().window().maximize();
		
		WebElement login= driver.findElement(By.xpath("//input[@type='text']"));
		login.sendKeys("dhanushc1112@gmail.com");
		
	
		WebElement paskey= driver.findElement(By.xpath("//input[@type='password']"));
		paskey.sendKeys("111201");
		
		
		WebElement element = driver.findElement(By.xpath("//img[@alt='Electronics']"));
		
		Actions b=new Actions(driver);
		
		b.moveToElement(element).perform();
			
	}
}
