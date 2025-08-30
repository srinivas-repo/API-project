package day1;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;

public class LoginTest {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
//		WebDriverManager.chromedriver().setup();
//		ChromeDriver driver = new ChromeDriver();
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://opensource-demo.orangehrmlive.com");
		driver.manage().window().maximize();		
		Thread.sleep(500);
		
		driver.findElement(By.xpath("//input[@name = 'username']")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@name = 'password']")).sendKeys("admin123");
		driver.findElement(By.cssSelector(".oxd-button")).click();
		String act_tittle = driver.getTitle();
		String exp_tittle = "OrangeHRM";
		
		if(act_tittle.equals(exp_tittle))
		{System.out.println("Test passed ");
		}
		else 
		{
			System.out.println("Failed ");
		}
		driver.quit();
		
	}
}

