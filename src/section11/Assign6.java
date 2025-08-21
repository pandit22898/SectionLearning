package section11;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

public class Assign6 {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Build Tool\\ChromeDriver\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		driver.findElement(By.xpath("//div[@id='checkbox-example']/fieldset/label[2]/input")).click();
		
		String checkBox = driver.findElement(By.xpath("//div[@id='checkbox-example']/fieldset/label[2]")).getText();
		
		
		WebElement dropdown = driver.findElement(By.id("dropdown-class-example"));
		Select dpdn = new Select(dropdown);
		dpdn.selectByVisibleText(checkBox);
		
		driver.findElement(By.name("enter-name")).sendKeys(checkBox);
		
		driver.findElement(By.id("alertbtn")).click();
		
		Assert.assertTrue(driver.switchTo().alert().getText().contains(checkBox));
		driver.switchTo().alert().accept();
		
		driver.close();
		

	}

}
