package PageFactoryPractice.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import PageFactoryPractice.Tests.BaseTest;

public class LoginPageLocators {
	
	@FindBy(name = "username")
	WebElement username;
	
	@FindBy(name = "password")
	WebElement password;
	
	@FindBy(xpath = "//button[@type = 'submit']")
	WebElement button;

	public LoginPageLocators() {
		
		PageFactory.initElements(BaseTest.driver, this); // this refers object of these above elements 
	}
	
	public void LoginApplication(String user, String passwords) {
		
		username.sendKeys(user);
		password.sendKeys(passwords);
		button.click();
		
	}
}
