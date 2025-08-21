package section10;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Chp88_89_WindowHandles {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Styloboy\\Desktop\\Selenium\\Installation\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/loginpagePractise/#");
		driver.findElement(By.partialLinkText("Free Access")).click();
		Set<String> Windows = driver.getWindowHandles();
		Iterator<String> i = Windows.iterator();
		String parentW = i.next();
		String childW = i.next();
		driver.switchTo().window(childW);
		
		String uName = driver.findElement(By.partialLinkText("rahulshettyacademy")).getText().split("@")[1];
		driver.switchTo().window(parentW);
		driver.findElement(By.id("username")).sendKeys(uName);
		driver.findElement(By.id("password")).sendKeys("learning");
		driver.findElement(By.id("signInBtn")).click();
		
	}

}
