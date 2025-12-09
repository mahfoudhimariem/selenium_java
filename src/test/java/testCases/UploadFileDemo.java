package testCases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UploadFileDemo {

	public static void main(String[] args) {
		
		//open chrome browser
		WebDriver driver = new ChromeDriver();
				
		//open url orange HRM
		driver.get("https://qatraining.fr/pages/features/file-upload.html");
				
		//maximize window
		driver.manage().window().maximize();
		WebElement btnUploadFile = driver.findElement(By.id("file-upload"));
		btnUploadFile.sendKeys("C:\\Users\\Seiffeddine Hamdi\\Desktop\\training1\\nature.jpg");
		
		//driver.quit();
		

	}

}
