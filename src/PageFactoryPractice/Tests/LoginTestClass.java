package PageFactoryPractice.Tests;

import org.testng.annotations.Test;

import PageFactoryPractice.pages.LoginPageLocators;

public class LoginTestClass extends BaseTest{
	
	
	@Test
	public void LoginPage() {
		
		LoginPageLocators login = new LoginPageLocators();
		login.LoginApplication("Admin", "admin123");
	}
	
}
