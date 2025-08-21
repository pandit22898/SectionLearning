package section12;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assign8 {

	public static void main(String[] args) throws InterruptedException {
	
		System.setProperty("webdriver.chrome.driver", "C:\\Build Tool\\ChromeDriver\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		driver.findElement(By.id("autocomplete")).sendKeys("Ind");
		
		Thread.sleep(2000);
		
		List<WebElement> countries = driver.findElements(By.cssSelector(".ui-menu-item-wrapper"));
		
		for(WebElement country : countries) {
			
			if (country.getText().equalsIgnoreCase("India")) {
				
				country.click();
			}
		}
		
		driver.close();

	}

}
