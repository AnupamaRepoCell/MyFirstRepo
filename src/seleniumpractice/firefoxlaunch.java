package seleniumpractice;

import org.openqa.selenium.firefox.FirefoxDriver;

public class firefoxlaunch {
	
	public static void main(String[] args)
	{
		
		System.setProperty("webdriver.gecko.driver", "C:\\Users\\Anupama Singh\\Downloads\\geckodriver-v0.exe");
		
		FirefoxDriver fdriver= new FirefoxDriver();
		
		fdriver.get("https://www.facebook.com");
		
	}

}
