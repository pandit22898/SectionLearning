package section13;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.Proxy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Chp105_Ext_PopUp_Proxy_Dwnd {

	public static void main(String[] args) {
		
		ChromeOptions options = new ChromeOptions();
		
		//Add Extension
		//options.addExtensions("pathofextensionfile");
		
		//Set Proxy
		Proxy proxyObj = new Proxy();
		proxyObj.setHttpProxy("ipaddress:1234:1234:1234");
		options.setCapability("proxy", proxyObj);
				
		//Disable Pop-up
		options.setExperimentalOption("excludeSwitches", Arrays.asList("disable-popup-blocking"));
		
		//Set download Directory
		Map<String, Object> prefsObj = new HashMap<String, Object>();
		prefsObj.put("download.default_directory", "/directory/path");
		options.setExperimentalOption("prefs", prefsObj);
		
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Styloboy\\Desktop\\Selenium\\Installation\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver(options);
		driver.get("https://expired.badssl.com/");
		System.out.println(driver.getTitle());
		
		
		
	}

}


