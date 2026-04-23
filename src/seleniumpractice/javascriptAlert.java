package seleniumpractice;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class javascriptAlert {
	
	public static void main(String[] args) throws InterruptedException {
		
		 System.setProperty("webdriver.chrome.driver", "C:\\\\Users\\\\chromedriver-win64\\\\chromedriver.exe");
			
			ChromeDriver driver = new ChromeDriver();
			
			driver.get("https://the-internet.herokuapp.com/javascript_alerts");
			
		driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();
			
			Alert al = driver.switchTo().alert();
			
			System.out.println("print alert message:"+al.getText());
			Thread.sleep(5000);
			al.accept();
	}

}
