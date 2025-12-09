package testCases;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CopyAndPasteDemo {
	
public static void main(String[] args) {
		
		//open chrome browser
		WebDriver driver = new ChromeDriver();
		
		//open url orange HRM
		driver.get("https://qatraining.fr/pages/features/copy-paste.html");
		
		//maximize window
		driver.manage().window().maximize();
		
		WebElement copyField = driver.findElement(By.id("copy-field"));
		copyField.sendKeys("Selenium Training");
		
		WebElement PasteArea = driver.findElement(By.id("paste-area"));
		
		//copy paste
		copyField.sendKeys(Keys.chord(Keys.CONTROL,"a"));
		copyField.sendKeys(Keys.chord(Keys.CONTROL,"c"));
		copyField.sendKeys(Keys.chord(Keys.CONTROL,"v"));
				
		driver.quit();
		
		
		
		

}
}