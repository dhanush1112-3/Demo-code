package org.in;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PrivateInform {

public static void main(String[] args) throws InterruptedException {
	
	
	WebDriver driver = new ChromeDriver();
	driver.get("https://demo.automationtesting.in/Frames.html");
	driver.manage().window().maximize();
 
	
	driver.switchTo().frame("singleframe");
	WebElement f = driver.findElement(By.xpath("//input[@type='text']"));
	f.sendKeys("1234");
	
	driver.switchTo().defaultContent();
	WebElement button=driver.findElement(By.xpath("//a[@href='#Multiple']"));
	button.click();
	Thread.sleep(200);
	
	driver.switchTo().frame("iframe-container");	
	driver.switchTo().frame("Container");
	Thread.sleep(200);
	WebElement p=driver.findElement(By.xpath("//input[@type='text'])[1]"));
	p.sendKeys("1233");
	driver.switchTo().defaultContent();
}
}
