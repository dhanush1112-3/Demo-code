package org.in;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FrameDine {

	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://omayo.blogspot.com/");
		
		WebElement  button=driver.findElement(By.id("prompt"));
		button.click();
		
		Alert alert = driver.switchTo().alert();
		
		String s = alert.getText();
		System.out.println(s);
	
		alert.sendKeys("dhanu");
		Thread.sleep(500);
		alert.accept();
		
		
		
	

	}
}

