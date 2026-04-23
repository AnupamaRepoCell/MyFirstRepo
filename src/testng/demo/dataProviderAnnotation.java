package testng.demo;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class dataProviderAnnotation {
	
	@Test(dataProvider="getDataSetForLogin")
	public void loginPage(String username, String Password) {
		
		 System.setProperty("webdriver.chrome.driver", "C:\\\\Users\\\\chromedriver-win64\\\\chromedriver.exe");
			
			ChromeDriver driver = new ChromeDriver();
		
			driver.get("https://www.facebook.com");
		
		driver.findElement(By.id("email")).sendKeys(username);
		driver.findElement(By.id("pass")).sendKeys(Password);
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
	}
	
	@DataProvider
	public Object [] [] getDataSetForLogin(){
		
		Object [] [] obj = new Object [2] [2];
		
		obj[0][0] = "Admin";
		obj[0][1] = "Admin@123";
		obj[1][0] = "Owner";
		obj[1][1] = "Owner@123";
		
		return obj;
		
	}

}
