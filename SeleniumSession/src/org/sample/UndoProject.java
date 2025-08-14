package org.sample;

import java.awt.Desktop.Action;
import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class UndoProject {

public static void main(String[] args) {
	
	WebDriver driver=new ChromeDriver();
	driver.get("https://www.flipkart.com/");
	
	WebElement electronics = driver.findElement(By.xpath("//span[text()='Electronics']"));
	
	Actions a=new Actions(driver);
	
	a.moveToElement(electronics).perform();
	
}

	}

