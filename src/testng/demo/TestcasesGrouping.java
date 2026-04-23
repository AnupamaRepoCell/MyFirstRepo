package testng.demo;

import org.testng.annotations.BeforeGroups;
import org.testng.annotations.Test;

public class TestcasesGrouping {
	//create xml file. add <groups> after <suit> then under <group> create <run><include name="anygroupname"/></run>
	// it will only run login methods.
	// for Before and After Groups we need to mention which group also. 
	//before After groups may also have multiple groups name.
	
	@BeforeGroups(groups="login")
	public void beforeGroup() {
		System.out.println("this is beforeGroup");
	}
	
	@BeforeGroups(groups="login")
	public void afterGroup() {
		System.out.println("this is beforeGroup");
	}
	
	@Test(groups= "login")
	public void login_1() {
		
		System.out.println("login_1");
	}
	
	@Test(groups= "login")
	public void login_2() {
		
		System.out.println("login_2");
	}

	
	@Test(groups= "reset")
	public void Reset_1() {
		
		System.out.println("reset_1");
	}

	
	@Test(groups= "reset")
	public void Reset_2() {
		
		System.out.println("Reset_2");
	}


}
