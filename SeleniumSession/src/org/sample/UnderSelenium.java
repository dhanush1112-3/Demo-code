package org.sample;

import java.awt.Desktop.Action;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class UnderSelenium {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.flipkart.com/");
		
		WebElement login= driver.findElement(By.xpath("//span['login']"));
		login.click();
		
		WebElement fill= driver.findElement(By.xpath("//input[@type='text'][2]"));
	    fill.sendKeys("7548840307"); 
		
				
		WebElement fashion = driver.findElement(By.xpath("//img[@alt='Fashion']"));
		
		Actions c= new Actions(driver);
		
		c.moveToElement(fashion).perform();
		
		
		
		
	}
}
