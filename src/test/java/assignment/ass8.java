package assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ass8 {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.goibibo.com/flights/?utm_source=bing&utm_medium=cpc&utm_campaign=DF-Brand-EM&utm_adgroup=Goibibo-Flight&utm_term=!SEM!DF!B!Brand!RSA!150035352!802301165!!e!goibibo%20flights!c!&msclkid=f40ec197b7981d586882a7eaeaff4111");
		Thread.sleep(5);
		driver.findElement(By.xpath("//div[@class='sc-12foipm-20 jPzQOy']//p[@class='sc-12foipm-4 czGBLf fswWidgetTitle']")).click();
		
	
	
	
	
	
	
	}

}
