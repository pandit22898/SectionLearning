package section8;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Chp61_Assertions {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		Assert.assertFalse(driver.findElement(By.cssSelector("input[name*='IndArm']")).isSelected());
		System.out.println(driver.findElement(By.cssSelector("input[name*='IndArm']")).isSelected());
		driver.findElement(By.cssSelector("input[name*='IndArm']")).click();
		Assert.assertTrue(driver.findElement(By.cssSelector("input[name*='IndArm']")).isSelected());
		System.out.println(driver.findElement(By.cssSelector("input[name*='IndArm']")).isSelected());
		System.out.println(driver.findElements(By.cssSelector("input[id*=ctl00_mainContent_chk]")).size());
		
		
		Assert.assertEquals(driver.findElement(By.xpath("//*[text()='1 Adult']")).getText(), "1 Adult");
		System.out.println(driver.findElement(By.xpath("//*[text()='1 Adult']")).getText());
		
		
		
	}

}
