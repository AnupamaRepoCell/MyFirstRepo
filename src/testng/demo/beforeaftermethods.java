package testng.demo;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class beforeaftermethods {
	
	//since class has only test cases thats why in console u will see 2 tests are passed
	
	@BeforeMethod
	public void login() {
		System.out.println("login is completed");
	}

	@AfterMethod
	public void logout() {
		System.out.println("logout is completed");
	}
	
	@Test
	public void addcart() {
		System.out.println("item is added to cart");
	}
	
	@Test
	public void removecart() {
		System.out.println("item is removed");
	}
}


