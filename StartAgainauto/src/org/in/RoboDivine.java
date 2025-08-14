package org.in;


import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class RoboDivine {

	public static void main(String[] args) throws AWTException, InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/test/upload/");
		
		Actions a=new Actions(driver);
		WebElement s =driver.findElement(By.xpath("//input[@class='upload_txt']"));
		a.moveToElement(s).click().perform();
		Thread.sleep(1000);
		
		Robot r = new Robot();
        for (int i = 0; i < 8; i++) {
            r.keyPress(KeyEvent.VK_TAB);
            r.keyRelease(KeyEvent.VK_TAB);
            Thread.sleep(200);
        }
            r.keyPress(KeyEvent.VK_DOWN);
            r.keyPress(KeyEvent.VK_DOWN);
            r.keyRelease(KeyEvent.VK_DOWN);
            
            r.keyPress(KeyEvent.VK_ENTER);
            r.keyRelease(KeyEvent.VK_ENTER);
            Thread.sleep(200);
            
            r.keyPress(KeyEvent.VK_TAB);
            r.keyRelease(KeyEvent.VK_TAB);
            
           r.keyPress(KeyEvent.VK_DOWN);
           r.keyPress(KeyEvent.VK_DOWN);
           r.keyPress(KeyEvent.VK_DOWN);
           r.keyRelease(KeyEvent.VK_DOWN);
           r.keyPress(KeyEvent.VK_ENTER);
           /// Thread.sleep(100);

		}
	}

	
		
	
		
		 
		
	

