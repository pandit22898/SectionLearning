package section11;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Chp98_99_Calendar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		

		String month = "8";
		String date = "15";
		String year = "2028";
		String[] expectedDate = {month,date,year};
		
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Styloboy\\Desktop\\Selenium\\Installation\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		driver.findElement(By.cssSelector(".react-date-picker__inputGroup__year")).click();
		driver.findElement(By.cssSelector("span[class*='react-calendar__navigation']")).click();
		driver.findElement(By.className("react-calendar__navigation__label")).click();

		driver.findElement(By.xpath("//button[text()='"+year+"']")).click();
		driver.findElements(By.cssSelector("button[class*='view__months__month']")).get(Integer.parseInt(month)-1).click();
		driver.findElement(By.xpath("//abbr[text()='"+date+"']")).click();
		
		List<WebElement> ActualDate= driver.findElements(By.cssSelector("input[class*='react-date-picker__inputGroup__input']"));
		
		for(int i = 0; i<ActualDate.size(); i++)
		{

			System.out.println(ActualDate.get(i).getAttribute("value"));
			Assert.assertEquals(ActualDate.get(i).getAttribute("value"), expectedDate[i]);
			
			
		}
		
	}

}
