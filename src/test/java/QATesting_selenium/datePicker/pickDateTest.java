package QATesting_selenium.datePicker;

import static org.testng.Assert.assertEquals;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class pickDateTest {
	public static final String URL = "https://jqueryui.com/datepicker/";
	
	public static final String IFRAME_XPATH = "//iframe[@class='demo-frame']";
	public static final String TODAY_CELL_XPATH = "//td[contains(@class, 'ui-datepicker-today')]";
	public static final String DATE_INPUT_XPATH = "//input[@id='datepicker']";
	
	WebDriver driver;
	@BeforeClass
	public void setUp() {
		driver = new ChromeDriver();
		driver.get(URL);
	}
	
	private String getTodayDate() {
		LocalDate today = LocalDate.now(); 
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        return today.format(formatter);
	}
	@Test 
	public void pickTodayDate() {
		WebElement iframeDate = driver.findElement(By.xpath(IFRAME_XPATH));
		driver.switchTo().frame(iframeDate);
		
		WebElement dateInput = driver.findElement(By.xpath(DATE_INPUT_XPATH));
		dateInput.click();
		WebElement todayCell = driver.findElement(By.xpath(TODAY_CELL_XPATH));
		todayCell.click();
		
		System.out.println(getTodayDate());
		
		assertEquals(dateInput.getAttribute("value"), getTodayDate());
		driver.switchTo().defaultContent();
	}
	
	@AfterClass
	public void tearDown() {
		if (driver != null) {
			driver.quit();
		}
	}
}
