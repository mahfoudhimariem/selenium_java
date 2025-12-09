package testCases;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClickJavascriptExceutorDemo {

	public static void main(String[] args) {
		//open chrome browser
		WebDriver driver = new ChromeDriver();
				
		//open url orange HRM
		driver.get("https://qatraining.fr/pages/features/login.html");
				
		//maximize window
		driver.manage().window().maximize();
				
		WebElement username = driver.findElement(By.id("username"));
		username.clear();
		username.sendKeys("mariem");
		
		WebElement password = driver.findElement(By.id("password"));
		password.clear();
		password.sendKeys("MA123");
		
		//click on login button with java script executor
		WebElement btnlogin = driver.findElement(By.xpath("WebElement password = driver.findElement(By.id(\"password\"));"));
		
		JavascriptExecutor js = (JavascriptExecutor) driver; 
		js.executeScript("arguments[0].click();", btnlogin);
		
		driver.quit();
		
		
		
		
		
		
		
	}

}
