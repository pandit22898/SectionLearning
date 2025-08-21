package section9;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Asgn3 {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Styloboy\\Desktop\\Selenium\\Installation\\chromedriver-win64.zip\\chromedriver-win64\\chromedriver.exe");
		driver.get("https://rahulshettyacademy.com/loginpagePractise/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		String uName = driver.findElement(By.cssSelector(".text-center.text-white b:nth-child(1)")).getText();
		String pwd = driver.findElement(By.cssSelector(".text-center.text-white b:nth-child(2)")).getText();
		
		driver.findElement(By.id("username")).sendKeys(uName);
		driver.findElement(By.id("password")).sendKeys(pwd);
		
		driver.findElement(By.xpath("//input[@value='user']/following-sibling::span")).click();
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(7));
		
		WebElement proceed = driver.findElement(By.id("okayBtn"));
		wait.until(ExpectedConditions.visibilityOf(proceed));
		proceed.click();
		
		
		WebElement dpdnEle = driver.findElement(By.cssSelector("select.form-control"));
		Select dpdn = new Select(dpdnEle);
		dpdn.selectByValue("consult");
		
		driver.findElement(By.id("terms")).click();
		
		driver.findElement(By.id("signInBtn")).click();
	
		wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//a[text()='Category 1']"))));
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,750)");
		
		wait.until(ExpectedConditions.visibilityOfAllElements(driver.findElements(By.cssSelector(".btn.btn-info"))));
	
		List<WebElement> items = driver.findElements(By.cssSelector(".btn.btn-info"));
		
		for(WebElement item:items) {
			
			item.click();
			
		}
		
		driver.findElement(By.cssSelector(".nav-link.btn.btn-primary")).click();
		
		
		
		
		
		
		
		
		
		

	}

}
