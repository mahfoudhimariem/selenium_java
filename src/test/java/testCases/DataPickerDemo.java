package testCases;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class DataPickerDemo {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://jqueryui.com/datepicker/");
		driver.manage().window().maximize();
		
		
	    // xliquer sur le champ pour afficher calendrier 
		WebElement frame = driver.findElement(By.xpath("//iframe[@class='demo-frame']"));
		driver.switchTo().frame(frame);
		
		WebElement dateInPut = driver.findElement(By.id("datepicker"));
		dateInPut.sendKeys("9/15/2021");
		dateInPut.click();
		
		//public class DatePicker2 {

			//public static void main(String[] args) {
			//	WebDriver driver = new ChromeDriver();
			//driver.get("https://jqueryui.com/datepicker/");
			//	driver.manage().window().maximize();

			//	WebElement btnFrame = driver.findElement(By.cssSelector(".demo-frame"));
				//driver.switchTo().frame(btnFrame);

				//WebElement datePicker = driver.findElement(By.id("datepicker"));
				
		//datePicker.click();
				
				//LocalDate today = LocalDate.of(2025, 12, 12);
				//String formattedDate = today.format(DateTimeFormatter.ofPattern("MM/dd/yyyy"));
				//datePicker.clear();
				//datePicker.sendKeys(formattedDate, Keys.ENTER);
				
				//String value = datePicker.getAttribute("value");
				//System.out.println("The date is : " + value);
				//Assertions.assertEquals("12/12/2025", value);
				
				//driver.quit();
				
			//}
		
		
        
	
		
		
	}

}
