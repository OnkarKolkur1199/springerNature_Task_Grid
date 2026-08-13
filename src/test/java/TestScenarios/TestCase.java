package TestScenarios;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TestCase extends BaseTest{
	
	@Test (priority = 0)
	void openDemoblazeURL() {
		driver.manage().window().maximize();
		driver.get("https://www.demoblaze.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
	@Test (priority = 1)
	void testLogin() throws InterruptedException {
		
		//Phones
        driver.findElement(By.xpath("//a[@id='itemc'][1]")).click();
        List<WebElement> myPhones = driver.findElements(By.xpath("//a[@class='hrefch']"));
        int phoneCount = myPhones.size();
        System.out.println("There are " + phoneCount + " phones present on the website.");

        //Laptops
        driver.findElement(By.xpath("//a[@id='itemc'][2]")).click();
        List<WebElement> myLaptops = driver.findElements(By.xpath("//a[@class='hrefch']"));
        int laptopCounts = myLaptops.size();
        System.out.println("There are " + laptopCounts + " laptops present on the website.");

        //Monitors
        driver.findElement(By.xpath("//a[@id='itemc'][3]")).click();
        List<WebElement> myMonitors = driver.findElements(By.xpath("//a[@class='hrefch']"));
        int monitorCounts = myMonitors.size();
        System.out.println("There are " + monitorCounts + " monitores present on the website.");

        Thread.sleep(3000);             
	}

}
