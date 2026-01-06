package selenium_basis;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class checkbox {
   
	WebDriver driver;
	
	@Before
	public void btest(){
		driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
	}
	@Test
	public void dtest() throws InterruptedException{
		WebElement check = driver.findElement(By.id("tuesday"));
		check.click();
		Thread.sleep(3000);
	
		boolean checkbox = check.isSelected();
		if(checkbox==true) {
			check.click();	
		}
	}
	@After
	public void atest(){
		
	}
	
}
