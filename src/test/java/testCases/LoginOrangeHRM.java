package testCases;

import java.time.Duration;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginOrangeHRM {

	public static void main(String[] args) throws InterruptedException {
		
		//open chrome browser
		WebDriver driver = new ChromeDriver();
		
		//implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		//open url orange HRM
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		//maximize window
		driver.manage().window().maximize();
		
		//wait 3 sec
		Thread.sleep(3000);
		
		//fill username
		driver.findElement(By.name("username")).clear();
		driver.findElement(By.name("username")).sendKeys("Admin");
		
		//fill password
		driver.findElement(By.name("username")).clear();
		driver.findElement(By.name("password")).sendKeys("admin123");
		
		//click on login button
		driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
		
		//validation enter dashboard page
		String titlePage = driver.findElement(By.xpath("//h6[normalise-space() = 'Dashboard']")).getText();
		Assertions.assertEquals(titlePage, "Dashboard");
		
		//kill session
		driver.quit();
		//close the actual window
		//driver.close();
		

	}

}
