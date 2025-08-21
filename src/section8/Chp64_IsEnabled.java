package section8;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Chp64_IsEnabled {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		System.out.println(driver.findElement(By.id("ctl00_mainContent_view_date2")).isEnabled());
		System.out.println(driver.findElement(By.xpath("//div[@class='picker-second']")).getAttribute("style"));
		driver.findElement(By.id("ctl00_mainContent_rbtnl_Trip_1")).click();
		System.out.println(driver.findElement(By.id("ctl00_mainContent_view_date2")).isEnabled());
		System.out.println(driver.findElement(By.xpath("//div[@class='picker-second']")).getAttribute("style"));
		
		if(driver.findElement(By.xpath("//div[@class='picker-second']")).getAttribute("style").contains("1"))
		{
			System.out.println("Is Enabled");
			Assert.assertTrue(true);
		}
		
		else {
			
			Assert.assertTrue(false);
		}
		
		
		
	}

}
