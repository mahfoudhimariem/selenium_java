package testCases;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDropDemo {

public static void main(String[] args) {
		
		//open chrome browser
		WebDriver driver = new ChromeDriver();
		
		//open url orange HRM
		driver.get("https://qatraining.fr/pages/features/drag-drop.html");
		
		//maximize window
		driver.manage().window().maximize();
		
		//instantiate Actions class
		Actions action = new Actions(driver);
		WebElement Source = driver.findElement(By.id("drag-item"));
		WebElement Targuet = driver.findElement(By.id("drop-zone"));
		action.dragAndDrop(Source,Targuet).perform();
		
		//validation succes messsage
		String succesMessage = driver.findElement(By.id("success-popup")).getText();
		Assertions.assertEquals(succesMessage, "Déposé avec succès !");
		
		driver.quit();
				
}
}

