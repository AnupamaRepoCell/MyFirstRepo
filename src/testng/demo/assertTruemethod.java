package testng.demo;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class assertTruemethod {
	
	@Test
	public void isRedirectingToCorrectPage() {
       System.setProperty("webdriver.chrome.driver", "C:\\\\Users\\\\chromedriver-win64\\\\chromedriver.exe");
		
		ChromeDriver driver = new ChromeDriver();
	
		driver.get("https://opensource-demo.orangehrmlive.com/index.php/auth/login");
		
		// boolean refereneVariable= driver.findelement(By.id("id value of checkbox").isselected();
		// assert.assertTrue(referenceVariable);
		
		//boolean refereneVariable= driver.findelement(By.linktext("link").isdisplayed();
		//assert.assertFalse(referenceVariable);
		
		//because these mehtods of assert rely on boolean values so we should use isselected(), isdispalyed() types actions to validate.
		
		
		
	}

}
