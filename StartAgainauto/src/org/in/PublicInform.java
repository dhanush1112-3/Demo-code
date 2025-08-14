package org.in;


import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PublicInform  {

	public static void main(String[] args) {
		
		WebDriver driver= new ChromeDriver();
		driver.get("https://omayo.blogspot.com/");
		
		WebElement button = driver.findElement(By.xpath("//input[@id='alert1']"));
		button.click();
		
		Alert alert = driver.switchTo().alert();
		
		String alertontype = alert.getText();
		System.out.println(alertontype);
		
		alert.accept();
}	
}

	
	
	

