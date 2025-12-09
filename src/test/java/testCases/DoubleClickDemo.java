package testCases;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DoubleClickDemo {
	
public static void main(String[] args) {
		
		//open chrome browser
		WebDriver driver = new ChromeDriver();
		
		//open url orange HRM
		driver.get("https://qatraining.fr/pages/features/double-click.html");
		
		//maximize window
		driver.manage().window().maximize();
		
		//instantiate Actions class
		Actions action = new Actions(driver);
		WebElement btnDoubleClick = driver.findElement(By.id("double-click-btn"));
		action.doubleClick(btnDoubleClick).perform();
		
		//validation succes messsage
		String succesMessage = driver.findElement(By.id("success-message")).getText();
		Assertions.assertEquals(succesMessage, "Double clic détecté avec succès!");
		
		driver.quit();
		
		
}

}
