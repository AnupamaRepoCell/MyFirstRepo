package seleniumpractice;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class csssselector {

	public static void main(String[] args) {
		
		 System.setProperty("webdriver.chrome.driver", "C:\\\\Users\\\\chromedriver-win64\\\\chromedriver.exe");
			
			ChromeDriver driver = new ChromeDriver();
			
			driver.get("https://www.facebook.com");
			
			// cssselector tagname id combo
			driver.findElement(By.cssSelector("input#email")).sendKeys("Admin");
			
			//contains method css selector
			driver.findElement(By.cssSelector("input[aria-label*='word']")).sendKeys("admin123");
			
			//starts with method css selector
			driver.findElement(By.cssSelector("button[type^='sub']")).click();

	}

}
