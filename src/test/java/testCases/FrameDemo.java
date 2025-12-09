package testCases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FrameDemo {
	
public static void main(String[] args) {
		
		//open chrome browser
		WebDriver driver = new ChromeDriver();
		
		//open url orange HRM
		driver.get("https://qatraining.fr/pages/features/frame-button.html");
		
		//maximize window
		driver.manage().window().maximize();
		driver.switchTo().frame("frame-button");
		WebElement btnFrame = driver.findElement(By.id("frame-button"));
		
		//perform for execute double click
		btnFrame.click();
		
		//accept alert 
		
		
		
}
}
