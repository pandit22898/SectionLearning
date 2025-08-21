package section8;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Chp53_StDp_While {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		System.out.println(driver.findElement(By.id("divpaxinfo")).getText());
		driver.findElement(By.id("divpaxinfo")).click();
		Thread.sleep(1000);
		
		int i=1;
		while(i<5) 
		{
		driver.findElement(By.id("hrefIncAdt")).click();
		i++;
		}
		
		System.out.println(driver.findElement(By.id("divpaxinfo")).getText());
		
		
		
		
		for(int a = 1; a<5; a++)	
		{
			driver.findElement(By.id("hrefIncChd")).click();	
		}
		
		System.out.println(driver.findElement(By.id("divpaxinfo")).getText());
		
		driver.findElement(By.id("btnclosepaxoption")).click();
		
	}

}
