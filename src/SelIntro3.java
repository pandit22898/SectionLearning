import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SelIntro3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Styloboy\\Desktop\\Selenium\\Installation\\chromedriver-win64.zip\\chromedriver-win64");
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		String print = driver.findElement(By.xpath("//*[text()='Holiday Packages']/parent::a/parent::li/following-sibling::li[2]")).getText();
		System.out.println(print);
		
		

	}

}
