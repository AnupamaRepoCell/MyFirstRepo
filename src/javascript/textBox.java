package javascript;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class textBox {

	public static void main(String[] args) {
System.setProperty("webdriver.chrome.driver", "C:\\\\Users\\\\chromedriver-win64\\\\chromedriver.exe");
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.get("https://opensource-demo.orangehrmlive.com/");
		
		//enter username
		WebElement username = driver.findElement(By.name("username"));
		
		//convert driver to js for javascript
		JavascriptExecutor js = driver ;
		
		js.executeScript("arguments[0].value='Admin'", username); // enter Admin value to username txtbox
		
		//another way of typing value to textbox is mentioned below
		// document.getelement script has been taken from INSPECT-CONSOLE page where no need to mention element locator.
		js.executeScript("document.getElementsByName('password').value='admin123'"); 
		
		WebElement submit = driver.findElement(By.xpath("//button[@type='submit']"));
		js.executeScript("arguments[0].click()", submit);
		

	}

}
