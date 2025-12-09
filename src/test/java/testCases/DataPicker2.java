package testCases;

import java.time.Month;
import java.util.Locale;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DataPicker2 {

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://jqueryui.com/datepicker/");
        driver.manage().window().maximize();
        
        WebElement frame = driver.findElement(By.xpath("//iframe[@class='demo-frame']"));
        driver.switchTo().frame(frame);
        WebElement dateInPut = driver.findElement(By.id("datepicker"));
        dateInPut.click();
        
        int targetYear = 2021;
        int targetMonth = 10; 
        
        // Get the currently displayed month and year in the datepicker
        while (true) {
            String displayedMonth = driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
            String displayedYear = driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
            int displayedYear1 = Integer.parseInt(displayedYear);
            
            // Convert the month name (e.g. "October") to a month number
            Month dm = Month.valueOf(displayedMonth.toUpperCase(Locale.ENGLISH));
            int displayedMonthNum = dm.getValue();

            // If we are already at the correct month and year, exit the loop
            if (displayedYear1 == targetYear && displayedMonthNum == targetMonth) {
                break;
            }

            // If the displayed month/year are later than the target date, click the “previous” button
            if (displayedYear1 > targetYear || (displayedYear1 == targetYear && displayedMonthNum > targetMonth)) {
                WebElement btnPrev = driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-w']"));
                btnPrev.click();
            } else {
                // Otherwise, click “next”
                WebElement btnNext = driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']"));
                btnNext.click();
            }

            Thread.sleep(500);
        }

        // Once at the correct month + year, click on day 15
        WebElement day15 = driver.findElement(By.xpath("//table[@class='ui-datepicker-calendar']//a[text()='15']"));
        day15.click();

        // Verify the value of the field
        String selectedDate = dateInPut.getAttribute("value");
        System.out.println("Selected date: " + selectedDate);

        driver.quit();

    }

}
