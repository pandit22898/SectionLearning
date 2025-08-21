package section14;

import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Chp120_Filter {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Styloboy\\Desktop\\Selenium\\Installation\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
		driver.manage().window().maximize();
		
		driver.findElement(By.id("search-field")).sendKeys("B");
		
		List<WebElement> Veggies = driver.findElements(By.xpath("//tr/td[1]"));
		Veggies.stream().map(s->s.getText()).forEach(s->System.out.println(s));
		
		List<WebElement> filteredList = Veggies.stream().filter(s->s.getText().contains("B")).collect(Collectors.toList());
		filteredList.stream().map(s->s.getText()).forEach(s->System.out.println(s));
		
		Assert.assertTrue(Veggies.equals(filteredList));
		
		
		
	
		
	}

}
