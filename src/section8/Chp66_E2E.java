package section8;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

public class Chp66_E2E {

	public static void main(String[] args) {
		
		// Select Country
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(7));
		driver.manage().window().maximize();
		
		driver.findElement(By.id("autosuggest")).sendKeys("Ind");
		List <WebElement> Options = driver.findElements(By.xpath("//a[@class='ui-corner-all']"));
		
		for(WebElement Option : Options)
			
			if(Option.getText().equalsIgnoreCase("India"))
			{
				Option.click();
				
			}
			else {
				System.out.println(Option.getText());
			}
		
		// Select Trip
		
		driver.findElement(By.id("ctl00_mainContent_rbtnl_Trip_0")).click();
		
		if (driver.findElement(By.xpath("//div[@class='picker-second']")).getAttribute("style").contains("0.5"));
		{
			System.out.println("Is Disabled");
			Assert.assertTrue(true);
		}
		
		// Family Friends Checkbox
		
		driver.findElement(By.id("ctl00_mainContent_chk_friendsandfamily")).click();
				
			
		// Select Country
		
		driver.findElement(By.id("ctl00_mainContent_ddl_originStation1_CTXT")).click();
		driver.findElement(By.xpath("//a[@value='BOM']")).click();
		driver.findElement(By.xpath("//div[@id='glsctl00_mainContent_ddl_destinationStation1_CTNR'] //a[@value='GOI']")).click();
	
		// Select Current Date
	
		driver.findElement(By.cssSelector(".ui-state-default.ui-state-highlight")).click();
		
		// Select Number of Adult and Childrens
		
		driver.findElement(By.id("divpaxinfo")).click();
		
		
		for (int i = 1; i<5; i++)
		{
		driver.findElement(By.id("hrefIncAdt")).click();
		}
		
		int a = 1;
		while(a<3)
		{
		driver.findElement(By.id("hrefIncChd")).click();
		a++;
		}
		
		driver.findElement(By.id("btnclosepaxoption")).click();
		
		System.out.println(driver.findElement(By.id("divpaxinfo")).getText());
		
		// Select Currency using Static Drop down
		
		WebElement dropdown = driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));
		Select ccy = new Select(dropdown);
		ccy.selectByIndex(1);
		System.out.println(ccy.getFirstSelectedOption().getText());
		
		// Search
		driver.findElement(By.id("ctl00_mainContent_btn_FindFlights")).click();
		
	}

}
