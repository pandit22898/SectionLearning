package section14;

import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Chp116_Sorting {

	public static void main(String[] args) {

		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Styloboy\\Desktop\\Selenium\\Installation\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
		driver.manage().window().maximize();
		
		driver.findElement(By.cssSelector("th[aria-label*='Veg']")).click();
		
		List<WebElement> Veggies = driver.findElements(By.xpath("//tr/td[1]"));
		
		List<String> originalList = Veggies.stream().map(s->s.getText()).collect(Collectors.toList());
		
		List<String> sortedList = Veggies.stream().map(s->s.getText()).sorted().collect(Collectors.toList());
		
		Assert.assertTrue(originalList.equals(sortedList));
		
		System.out.println(originalList);
		System.out.println(sortedList);
		
		
		
		
		
	}

}
