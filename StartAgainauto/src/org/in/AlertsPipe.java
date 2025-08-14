package org.in;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class AlertsPipe {

	public static void main(String[] args) {
		
		WebDriver driver= new ChromeDriver();
		driver.get("https://omayo.blogspot.com/");
		driver.manage().window().maximize();
		
		WebElement Button = driver.findElement(By.xpath("//select[@id=\"drop1\"]"));
		Button.click();
		
		 Select dropdown = new Select(Button);
		 dropdown.selectByIndex(2);
		
		
	}
}
