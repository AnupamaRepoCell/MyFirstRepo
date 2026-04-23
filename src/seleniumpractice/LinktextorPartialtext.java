package seleniumpractice;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinktextorPartialtext {
	
	public static void main(String[] args) {
		
		
		 System.setProperty("webdriver.chrome.driver", "C:\\\\Users\\\\chromedriver-win64\\\\chromedriver.exe");
			
			ChromeDriver driver = new ChromeDriver();
			
			driver.get("https://www.facebook.com");
			
			//driver.findElement(By.linkText("Forgot password?")).click();
			
			driver.findElement(By.partialLinkText("password?")).click();
			
			/* link text used when link name is fixed whereas Partial link can be used when specific link keeps changing country wise.
			 * example in India forgotton password link on facebook is different than American facebook. so we can use only password? with 
			 * the use od PRTIl link text.
			 */
			
	}

}
