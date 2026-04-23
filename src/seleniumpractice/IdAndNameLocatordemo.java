package seleniumpractice;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class IdAndNameLocatordemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
  System.setProperty("webdriver.chrome.driver", "C:\\\\Users\\\\chromedriver-win64\\\\chromedriver.exe");
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.get("https://www.facebook.com");
		
		driver.findElement(By.id("email")).sendKeys("test@test.com");
		driver.findElement(By.name("pass")).sendKeys("1234");
		
		

	}

}
