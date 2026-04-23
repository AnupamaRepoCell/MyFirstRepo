package seleniumpractice;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class multipleTabs {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "C:\\\\Users\\\\chromedriver-win64\\\\chromedriver.exe");
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.get("https://www.icicibank.com/");
		
		
		
		WebElement login = driver.findElement(By.xpath("//button[@class='hed-dropdown-toggle login-toggle']"));
		login.click();
       driver.findElement(By.xpath("//a[@title='Personal ']")).click();
       
    // to get focused window ID below is the line of code
    		String windowID = driver.getWindowHandle();
    		System.out.println("current window ID is :"+windowID);
       
       driver.findElement(By.partialLinkText("About")).click();
       
       // to return all tabs window ID and change focus from one tab to another tab
       Set <String> allWindows = driver.getWindowHandles();
       
       for(String s:allWindows) {
    	   
    	   if(!s.equals(windowID)) {
    		   
    		   driver.switchTo().window(s);
    	   }
       }
		
       driver.findElement(By.linkText("HISTORY")).click();
	}

}
