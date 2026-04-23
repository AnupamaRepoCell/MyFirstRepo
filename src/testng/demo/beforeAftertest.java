package testng.demo;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class beforeAftertest {
	
	//in its file XML if you write two tests tags then this class will execute twice .
	//beforeAfter tests means before Test will execute first before all tests execution of the class
	//whereas after test will execute in the last after execution of all test cases.
	
	@BeforeTest
	public void openBrowser() {
		System.out.println("browser is open");
	}
	
	@AfterTest
	public void closeBrowser() {
		System.out.println("browser is closed");
	}
	
	@Test
	public void login() {
		System.out.println("login is completed");
	}
	
	@Test
	public void search() {
		System.out.println("search is completed");
	}
	
	@Test
	public void logout() {
		System.out.println("logout is completed");
	}
	

}
