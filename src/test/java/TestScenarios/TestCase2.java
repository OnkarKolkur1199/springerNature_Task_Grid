package TestScenarios;

import java.time.Duration;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class TestCase2 extends BaseTest{
		
	@Test (priority = 0)
	void openDemoShopURL() {
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
	@Test (priority = 1)
	void openLoginPage() throws InterruptedException {
		driver.findElement(By.xpath("//a[@class='ico-login']")).click();
	}
	
	@Test (priority = 2)
	void testLogin() throws InterruptedException {
		driver.findElement(By.xpath("//input[@type='text' and @class='email']")).sendKeys("onkarkolkur1999@gmail.com");
		driver.findElement(By.xpath("//input[@type='password' and @class='password']")).sendKeys("Happy@1199");
		driver.findElement(By.xpath("//input[@type='submit' and @class='button-1 login-button']")).click();
		Thread.sleep(3000);
	}

}
