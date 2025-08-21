package section11;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Chp96_WindowHandles_GetTitle {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
	
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Styloboy\\Desktop\\Selenium\\Installation\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");	
		System.out.println(driver.findElements(By.tagName("a")).size());
		
		WebElement footerDriver = driver.findElement(By.xpath("//table[@class='gf-t']"));
		System.out.println(footerDriver.findElements(By.tagName("a")).size());
		
		WebElement columnDriver = footerDriver.findElement(By.xpath("//tbody/tr/td[1]/ul"));		
		System.out.println(columnDriver.findElements(By.tagName("a")).size());
		
		
		for(int a=1; a<columnDriver.findElements(By.tagName("a")).size(); a++)
		{
			
			String clickLink = Keys.chord(Keys.CONTROL, Keys.ENTER);
			columnDriver.findElements(By.tagName("a")).get(a).sendKeys(clickLink);
				
		}
		
		
		Set<String> w = driver.getWindowHandles();
		Iterator<String> i = w.iterator();
		
		while(i.hasNext())
		{
			
			driver.switchTo().window(i.next());
			System.out.println(driver.getTitle());
			
		}
		
		
	}

}
