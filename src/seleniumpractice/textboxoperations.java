package seleniumpractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class textboxoperations {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "C:\\\\Users\\\\chromedriver-win64\\\\chromedriver.exe");
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.get("https://the-internet.herokuapp.com/forgot_password");
		
		WebElement emailTextBox= driver.findElement(By.name("email"));
		
		System.out.println("is Text Box is displayed:"+emailTextBox.isDisplayed());
		System.out.println("Is it enabled:"+emailTextBox.isEnabled());
		emailTextBox.sendKeys("test.test@tst.com");
		Thread.sleep(5000);
		String entervalue= emailTextBox.getAttribute("value");
		System.out.println("display entered value:"+entervalue);
		emailTextBox.clear();
		
		
		

	}

}
