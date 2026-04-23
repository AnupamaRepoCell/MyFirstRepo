package seleniumpractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class dropdownoperation {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\\\Users\\\\chromedriver-win64\\\\chromedriver.exe");
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.get("https://www.facebook.com/r.php");
		
		WebElement monthDropdown= driver.findElement(By.id("month"));
		
		Select selectDropDownText= new Select(monthDropdown);
		
		selectDropDownText.selectByIndex(2);
		
		WebElement selectedText = selectDropDownText.getFirstSelectedOption();
		
		System.out.println("write selected vale:"+selectedText.getText());
		

	}

}
