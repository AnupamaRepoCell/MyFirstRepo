package PageFactoryPractice.Tests;

import org.testng.annotations.Test;

import PageFactoryPractice.pages.HomePageLocators;

public class LogoutTestClass extends BaseTest{
	
	
	@Test
	public void logoutPage() {
		
		HomePageLocators logout = new HomePageLocators();
		logout.logOut();
	}

}
