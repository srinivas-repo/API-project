package assignment;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Assgn2 {

	public static void main(String[] args) {
		
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/angularpractice/");
		driver.findElement(By.name("name")).sendKeys("sriinivas");
		driver.findElement(By.name("email")).sendKeys("assrinu3@gmail.com");
		driver.findElement(By.id("exampleInputPassword1")).sendKeys("srinivas");
		driver.findElement(By.id("exampleCheck1")).click();
		driver.findElement(By.id("exampleFormControlSelect1"));
		
		Select select = new Select(driver.findElement(By.id("exampleFormControlSelect1")));
		select.selectByIndex(0);
		
		driver.findElement(By.id("inlineRadio2")).click();
		driver.findElement(By.name("bday")).sendKeys("02-02-2000");
		driver.findElement(By.xpath("//input[@type ='submit']")).click();
//		WebElement msg=driver.findElement(By.cssSelector(".alert.alert-success.alert-dismissible"));
		System.out.println(driver.findElement(By.cssSelector(".alert.alert-success.alert-dismissible")).getText());
		
		
	}
}
