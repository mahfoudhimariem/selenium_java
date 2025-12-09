package testCases;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class RightClickDemo {

public static void main(String[] args) {
		
		//open chrome browser
		WebDriver driver = new ChromeDriver();
		
		//open url orange HRM
		driver.get("https://qatraining.fr/pages/features/right-click.html");
		
		//maximize window
		driver.manage().window().maximize();
		
		//instantiate Actions class
		Actions action = new Actions(driver);
		WebElement btnRightClick = driver.findElement(By.id("right-click-button"));
		action.contextClick(btnRightClick).perform();
		
		//validation succes messsage
		String succesMessage = driver.findElement(By.id("success-message")).getText();
		Assertions.assertEquals(succesMessage, "Clic droit détecté avec succès !");
		
		driver.quit();

}	
		
}
