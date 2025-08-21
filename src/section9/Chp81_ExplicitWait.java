package section9;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Chp81_ExplicitWait {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Styloboy\\Desktop\\Selenium\\Installation\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		
		String[] items = {"Beetroot","Cucumber","Pumpkin","Potato","Capsicum"};
		
		driver.get("https://rahulshettyacademy.com/seleniumPractise/");
		
		
		addToCart(driver, items);
		driver.findElement(By.xpath("//a[@class='cart-icon']")).click();
		driver.findElement(By.xpath("//*[contains(text(),'TO CHECKOUT')]")).click();
		
		
		WebDriverWait exWait = new WebDriverWait(driver, Duration.ofSeconds(3));
		exWait.until(ExpectedConditions.visibilityOfElementLocated(By.className("promoCode")));
		driver.findElement(By.className("promoCode")).sendKeys("rahulshettyacademy");
		
		exWait.until(ExpectedConditions.visibilityOfElementLocated(By.className("promoBtn")));
		driver.findElement(By.className("promoBtn")).click();
		
		
		WebDriverWait exWait2 = new WebDriverWait(driver, Duration.ofSeconds(7));
		exWait2.until(ExpectedConditions.visibilityOfElementLocated(By.className("promoInfo")));
		System.out.println(driver.findElement(By.className("promoInfo")).getText());
		
		
	}
	
	public static void addToCart(WebDriver driver, String[] items)
	{	
		List itemsNeeded = Arrays.asList(items);
		List<WebElement> listOfProducts = driver.findElements(By.xpath("//h4[@class='product-name']"));
		
		for(int i =1; i<listOfProducts.size(); i++)
		{
			
			String[] product = listOfProducts.get(i).getText().split("-");
			String formattedProduct = product[0].trim();
			
			
			int j=0;
			if(itemsNeeded.contains(formattedProduct))
				
			{
				j++;
				
				driver.findElements(By.xpath("//div[@class='product-action']/button")).get(i).click();
				
				if(j==items.length)
				{
					
					break;
				}
				
				
				
			}
			
		}
		
		
	}
	
	

}
