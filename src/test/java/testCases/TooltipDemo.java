package testCases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TooltipDemo {

	public static void main(String[] args) {
	
			
			//open chrome browser
			WebDriver driver = new ChromeDriver();
			
			//open url orange HRM
			driver.get("https://qatraining.fr/pages/features/tooltip.html");
			
			//maximize window
			driver.manage().window().maximize();
			
			WebElement toolTip = driver.findElement(By.xpath("//div[@class='tooltip-classic']"));
			String textToolTip = toolTip.getDomAttribute("data-tooltip");
			
			if(textToolTip.equals("Ceci est un tooltip classique")) {
			System.out.println("Pass: ToolTip matching value");
			} else {
			System.out.println("Failed:ToolTip is not matching value");
			}
			driver.quit();
			
	}

}
