package section8;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Chp58_AutoSugg_DpDn {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.findElement(By.id("autosuggest")).sendKeys("in");
		Thread.sleep(2000);
		
		List <WebElement> options = driver.findElements(By.cssSelector("li[class='ui-menu-item\'] a"));
		
		for(WebElement option : options) 
		{
			if (option.getText().equalsIgnoreCase("Singapore")){
			
			System.out.println(option.getText());	
			option.click();
			break;
		}
				
			else {
				System.out.println(option.getText());
			}
			
		}
	
	
	}

	
	
	
	
}
