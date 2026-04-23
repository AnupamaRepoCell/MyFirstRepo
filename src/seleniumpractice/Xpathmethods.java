package seleniumpractice;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpathmethods {
	
	public static void main(String[] args) {
		
		 System.setProperty("webdriver.chrome.driver", "C:\\\\Users\\\\chromedriver-win64\\\\chromedriver.exe");
			
			ChromeDriver driver = new ChromeDriver();
			
			driver.get("https://www.facebook.com/r.php");
			
			//Absolute xpath below
			//driver.findElement(By.xpath("html/body/div/div/div/div/div/div/div[2]/div/div/form/div/div/input")).sendKeys("anupama singh");
			
			//relative xpath example below
			//driver.findElement(By.xpath("//input[@aria-label='Email or phone number']")).sendKeys("ssss.sss@yahoo.com");
			
			//various methods contains method below
			//driver.findElement(By.xpath("//input[contains(@aria-label,'First')]")).sendKeys("anupama");
			
			//starts-with method below
			//driver.findElement(By.xpath("//input[starts-with(@aria-label,'First')]")).sendKeys("anupama");
			
			//text method below
			//driver.findElement(By.xpath("//button[text()='Sign Up']")).click();
			
			//child "//div[@attribute='value']/child::button"
			// parent "//div[@attribute='value']/parent::tagname/parent::tagname" thats how u can travel from ne parent to another parent.
			//sibling  "//tagname[@attribute='vale']/following-sibling::tagname"
			//preceding sibling is vice versa of above sibling.
			
			//using operators method.
			driver.findElement(By.xpath("//input[@type='text' and @name='firstname']")).sendKeys("Anupama");
			
			
		
			
			
			
			
			
	}

}
