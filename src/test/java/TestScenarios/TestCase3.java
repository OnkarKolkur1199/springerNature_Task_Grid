package TestScenarios;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class TestCase3 {
	
WebDriver driver;
	
	@Test (priority = 0)
	void setUp() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.saucedemo.com/v1/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
	@Test (priority = 1)
	void testLogin() throws InterruptedException {
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("standard_user");
		driver.findElement(By.xpath("//input[@type='password']")).sendKeys("secret_sauce");
		Thread.sleep(2000);
	}
	
	@Test (priority = 2)
	void clickOnSubmit() throws InterruptedException {
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		Thread.sleep(3000);
	}
	
	@Test (priority = 3)
	void validateHomePage() throws InterruptedException, AWTException {
		Boolean logo = driver.findElement(By.xpath("//div[@class='app_logo']")).isDisplayed();
		if(logo==true) {
			System.out.println("Login Success");
		}
		else {
			System.out.println("Login Fail");
		}
		Thread.sleep(1500);
		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);
		Thread.sleep(1500);
	}
	
	@Test (priority = 5)
	void tearDown() {
		driver.quit();
	}

}
