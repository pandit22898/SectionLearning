package section8;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Chp60_CheckBox {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		System.out.println(driver.findElement(By.cssSelector("input[name*='IndArm']")).isSelected());
		driver.findElement(By.cssSelector("input[name*='IndArm']")).click();
		System.out.println(driver.findElement(By.cssSelector("input[name*='IndArm']")).isSelected());
		
		System.out.println(driver.findElements(By.cssSelector("input[id*=ctl00_mainContent_chk]")).size());
		

	}

}
