package testCases;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PracticeSwitchWindow {

	public static void main(String[] args) {
		
			
			//open chrome browser
			WebDriver driver = new ChromeDriver();
			
			//open url orange HRM
			driver.get("https://qatraining.fr/pages/features/window-focus.html");
			
			//maximize window
			driver.manage().window().maximize();
			
			
			//store and print the name of the first window
			Set<String>handle = driver.getWindowHandles();
			System.out.println(handle);
			
			WebElement btnOpenWindow = driver.findElement(By.id("open-window-btn"));
			btnOpenWindow.click();
			
			
			//store and print the name of all windows
			Set<String>handles = driver.getWindowHandles();
			System.out.println(handles);
			
			//pass window to handle another window
			for(String handle1 : handles) {
				driver.switchTo().window(handle1);
			}
			
			WebElement btnCloseWindow = driver.findElement(By.xpath("//button[@onclick='window.close()']"));
			btnCloseWindow.click();
			
			
			driver.quit();
			
			

	}

}
