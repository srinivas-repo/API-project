package assignment;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Assgnm3 {

	public static void main(String[] args) throws InterruptedException {
		
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		
		WebDriverWait w = new WebDriverWait(driver,Duration.ofSeconds(5));
		driver.get("https://rahulshettyacademy.com/loginpagePractise/");
		driver.manage().window().maximize();
		driver.findElement(By.name("username")).sendKeys("rahulshettyacademy");
		driver.findElement(By.name("password")).sendKeys("learning");
//		driver.findElement(By.xpath("(//span[@class='checkmark'])[1]")).click();
		
//		driver.findElement(By.xpath("(//div[@class='form-group']/div/label[2]")).click();
		driver.findElement(By.xpath("//div[@class='form-group']/div/label[2]")).click();
		Thread.sleep(2000);

		driver.findElement(By.id("okayBtn")).click();
		WebElement dropdown = driver.findElement(By.xpath("//select[@class='form-control']"));
		Select select = new Select(dropdown);
		select.selectByVisibleText("Consultant");
		
		driver.findElement(By.xpath("//input[@id='terms']")).click();
		
		
		
		w.until(ExpectedConditions.visibilityOfElementLocated(By.id("signInBtn")));
		driver.findElement(By.id("signInBtn")).click();
		
		w.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class = 'card-footer']/button")));
		
		List<WebElement> items =driver.findElements(By.xpath("//div[@class = 'card-footer']/button"));
		
		for(int i =0; i<items.size();i++) {
			
			items.get(i).click();
			
			
			
		}
		
		driver.findElement(By.xpath("//a[@class = 'nav-link btn btn-primary']")).click();
		System.out.println("porgram completd test passed");
		
		driver.quit();
		
	}

}
