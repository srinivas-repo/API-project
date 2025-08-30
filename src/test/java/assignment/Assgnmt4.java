package assignment;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assgnmt4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/");
		driver.findElement(By.xpath("//a[text() = 'Multiple Windows']")).click();
		driver.findElement(By.xpath("//a[text() = 'Click Here']")).click();
		Set<String> wins = driver.getWindowHandles();
		Iterator<String> it = wins.iterator();
		String parent = it.next();
		String child = it.next();
		driver.switchTo().window(child);
		System.out.println(driver.findElement(By.xpath("//div[@class = 'example']/h3")).getText());
		driver.switchTo().window(parent);
		System.out.println(driver.findElement(By.xpath("//div[@class = 'example']/h3")).getText());
		System.out.println("Test passed ");
		
		
		

	}

}
