package testCases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Google {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com/?hl=fr");
		
		WebElement textArea = driver.findElement(By.xpath("//textarea[@id='APjFqb']"));
		textArea.sendKeys("Selenium WebDriver");
		WebElement btnSearch = driver.findElement(By.xpath("//div[@class='FPdoLc lJ9FBc']//input[@name='btnK']"));
		btnSearch.click();
		//textArea.submit();
		
		
		
	}

}
