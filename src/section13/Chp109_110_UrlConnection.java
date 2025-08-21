package section13;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Chp109_110_UrlConnection {

	public static void main(String[] args) throws MalformedURLException, IOException {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Styloboy\\Desktop\\Selenium\\Installation\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		String link = driver.findElement(By.cssSelector("a[href*='broken']")).getAttribute("href");
		
		HttpURLConnection  conn = (HttpURLConnection)new URL(link).openConnection();
		conn.setRequestMethod("HEAD");
		conn.connect();
		int status = conn.getResponseCode();
		System.out.println(status);
		
		

	}

}
