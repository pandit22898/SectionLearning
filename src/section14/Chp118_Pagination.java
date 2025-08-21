package section14;

import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Chp118_Pagination {

	public static void main(String[] args) {
	
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Styloboy\\Desktop\\Selenium\\Installation\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
		driver.manage().window().maximize();
		
		driver.findElement(By.cssSelector("th[aria-label*='Veg']")).click();
		
		List<String> PriceVeggie;
		
		do {
			
			List<WebElement> Veggies = driver.findElements(By.xpath("//tr/td[1]"));
		
			PriceVeggie = Veggies.stream().filter(s->s.getText().equalsIgnoreCase("Rice"))
				.map(s->getPrice(s)).collect(Collectors.toList());
			
			if(PriceVeggie.size()<1) {
				
				driver.findElement(By.xpath("//a[@aria-label='Next']")).click();
				
				}
			
			} while(PriceVeggie.size()<1);
		
		
		
		PriceVeggie.stream().forEach(s->System.out.println(s));
		
		
		}
	
		
		private static String getPrice(WebElement s) {
		
		String price = s.findElement(By.xpath("following-sibling::td[1]")).getText();
		return price;
		
	}
	
	
}
