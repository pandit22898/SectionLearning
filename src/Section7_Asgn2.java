import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Section7_Asgn2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Styloboy\\Desktop\\Selenium\\Installation\\chromedriver-win64.zip\\chromedriver-win64\\chromedriver.exe");
		driver.get("https://rahulshettyacademy.com/angularpractice/");
		driver.manage().window().maximize();
		
		driver.findElement(By.name("name")).sendKeys("Pramod Pandit");
		driver.findElement(By.name("email")).sendKeys("pramod@gmail.com");
		
		driver.findElement(By.id("exampleInputPassword1")).sendKeys("Pramod@14");
		
		driver.findElement(By.id("exampleCheck1")).click();
		
		WebElement genderEle = driver.findElement(By.id("exampleFormControlSelect1"));
		Select gender = new Select(genderEle);
		
		gender.selectByVisibleText("Male");
		
		driver.findElement(By.id("inlineRadio2")).click();
		
		driver.findElement(By.name("bday")).sendKeys("01-01-2000");
		
		driver.findElement(By.cssSelector("input[value='Submit']")).click();
		
		
		String message = driver.findElement(By.cssSelector(".alert.alert-success.alert-dismissible")).getText();
		System.out.println(message);
		
		
		
		
		
		
		
	}

}
