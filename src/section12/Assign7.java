package section12;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assign7 {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Build Tool\\ChromeDriver\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		List<WebElement> tableRows = driver.findElements(By.xpath("//table[@class='table-display']/tbody/tr"));
		List<WebElement> tableCols = driver.findElements(By.xpath("//table[@class='table-display']/tbody/tr[1]/th"));
		
		int rowSize = tableRows.size();
		int colSize = tableCols.size();
		
		System.out.println(rowSize);
		System.out.println(colSize);
		
		ArrayList<Object> values = new ArrayList<Object>();
		
		
		for(int i = 1; i<=colSize; i++) {
			
			values.add(driver.findElement(By.xpath("//table[@class='table-display']/tbody/tr[3]/td["+i+"]")).getText());
		}
		
		System.out.println("Instructor : " + values.get(0) + "Course : " + values.get(1) + "Price : " + values.get(2));
		
		driver.close();
		

	}

}
