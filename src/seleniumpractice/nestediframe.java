package seleniumpractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class nestediframe {

	public static void main(String[] args) {
		
		 System.setProperty("webdriver.chrome.driver", "C:\\\\Users\\\\chromedriver-win64\\\\chromedriver.exe");
			
			ChromeDriver driver = new ChromeDriver();
			
			driver.get("https://the-internet.herokuapp.com/nested_frames");
			
			//Switching to parent frame from window
			driver.switchTo().frame("frame-top");
			
			//switching to child frame from parent frame
			driver.switchTo().frame("frame-middle");
			
			WebElement txt=driver.findElement(By.id("content"));
			System.out.println("name of the frame is"+txt.getText());
			
			//coming out from child to parent frame
			driver.switchTo().parentFrame();
			//coming out from parent to normal window
			driver.switchTo().defaultContent();
			
			
			
			
			

	}

}
