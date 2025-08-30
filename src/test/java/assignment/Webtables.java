package assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Webtables {
	
	
	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		List<WebElement> columns = driver.findElements(By.xpath("//table[@class='table-display']//th"));
		System.out.println(columns.size());
		
		List<WebElement> rows = driver.findElements(By.xpath("//table[@class='table-display']//tr"));
		System.out.println(rows.size());
		
		List<WebElement> data1 = driver.findElements(By.xpath("//table[@class='table-display']//tr[3]//td"));
		
		System.out.println(data1.size());
		
		for(WebElement name : data1) {
			
			System.out.println(name.getText());
			
		}
		
		
		
		
	}

}
