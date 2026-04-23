package seleniumpractice;

import org.openqa.selenium.ie.InternetExplorerDriver;

public class ielaunch {
	
	public static void main(String[] args) {
		
		System.setProperty("webdriver.ie.driver", "C:\\Users\\Anupama Singh\\Downloads\\IEDriverServer_x64_4.14.0.exe");
	
		InternetExplorerDriver iedriver=new InternetExplorerDriver();
		
		
		iedriver.get("https://www.google.com");
		
	}
	

}
