package testCases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class MultiSelectDropDownDemo {

public static void main(String[] args) {
		
		//open chrome browser
		WebDriver driver = new ChromeDriver();
		
		//open url orange HRM
		driver.get("https://demoqa.com/select-menu");
		
		//maximize window
		driver.manage().window().maximize();
		
		WebElement dropdownMenu = driver.findElement(By.id("dropdown-menu"));
		Select dropDownList = new Select(dropdownMenu);
}
}