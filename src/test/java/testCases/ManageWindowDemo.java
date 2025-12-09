package testCases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ManageWindowDemo {

	public static void main(String[] args) throws InterruptedException {
		
        WebDriver driver = new ChromeDriver();
		
		//open url orange HRM
		driver.get("https://qatraining.fr/index.html");
				
		//maximize window
		driver.manage().window().maximize();
		
		WebElement menu = driver.findElement(By.xpath("//a[normalize-space()='Quiz']"));
		menu.click();
		
		//back
		driver.navigate().back();
		Thread.sleep(3000);
		
		//forward
		driver.navigate().forward();
		Thread.sleep(3000);
		
		//refresh
		driver.navigate().refresh();
		Thread.sleep(3000);
		
		driver.quit();

	}

}
