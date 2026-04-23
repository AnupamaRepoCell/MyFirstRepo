package PageFactoryPractice.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import PageFactoryPractice.Tests.BaseTest;

public class HomePageLocators {
	
	@FindBy(xpath="//img[@alt='profile picture']")
	WebElement profile;
	
	@FindBy(linkText="Logout")
	WebElement logout;
	
	public HomePageLocators() {
		
		PageFactory.initElements(BaseTest.driver, this);
	}
	
	public void logOut() {
		
		profile.click();
		logout.click();
	}

}
