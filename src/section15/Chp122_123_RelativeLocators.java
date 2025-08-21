package section15;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

import static org.openqa.selenium.support.locators.RelativeLocator.*;

public class Chp122_123_RelativeLocators {

	public static void main(String[] args) {

		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Styloboy\\Desktop\\Selenium\\Installation\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://rahulshettyacademy.com/angularpractice/");
		driver.manage().window().maximize();
		
		//above
		WebElement nameBox = driver.findElement(By.name("name"));
		System.out.println(driver.findElement(with(By.tagName("label")).above(nameBox)).getText());
		
		//below
		WebElement dateOfBirth = driver.findElement(By.xpath("//*[text()='Date of Birth']"));
		System.out.println(driver.findElement(with(By.tagName("input")).below(dateOfBirth)).getAttribute("type"));
		
		//toLeftOf
		WebElement checkBox = driver.findElement(By.xpath("//*[text()='Check me out if you Love IceCreams!']"));
		driver.findElement(with(By.tagName("input")).toLeftOf(checkBox)).click();
		
		//toRightOf
		WebElement radioButton = driver.findElement(By.id("inlineRadio1"));
		System.out.println(driver.findElement(with(By.tagName("label")).toRightOf(radioButton)).getText());
	}

}
