package assignment;
import java.time.Duration;

import java.util.Arrays;

import java.util.List;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.WebElement;

import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.support.ui.ExpectedConditions;

import org.openqa.selenium.support.ui.Select;

import org.openqa.selenium.support.ui.WebDriverWait;



public class Assignment05 {



public static void main(String[] args) throws InterruptedException {

WebDriver driver = new ChromeDriver();

driver.get("https://rahulshettyacademy.com/loginpagePractise/");

driver.findElement(By.id("username")).sendKeys("rahulshettyacademy"); //enter username

driver.findElement(By.id("password")).sendKeys("learning"); //enter password

driver.findElement(By.xpath("//div[@class='form-group']/div/label[1]")).click(); //select admin

System.out.println(driver.findElement(By.xpath("//div[@class='form-group']/div/label[1]")).getText());

driver.findElement(By.xpath("//div[@class='form-group']/div/label[2]")).click(); //select user

Thread.sleep(2000);

driver.findElement(By.id("okayBtn")).click();

System.out.println(driver.findElement(By.xpath("//div[@class='form-group']/div/label[2]")).getText());

driver.findElement(By.xpath("//select[@class='form-control']")).click();

WebElement staticdropdown = driver.findElement(By.xpath("//select[@class='form-control']"));

Select dropdown=new Select(staticdropdown);

dropdown.selectByIndex(2);

driver.findElement(By.xpath("//input[@id='terms']")).click();

driver.findElement(By.xpath("//input[@id='signInBtn']")).click(); //sign in

//Thread.sleep(15000);

WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(15));

wait.until(ExpectedConditions.urlMatches("https://rahulshettyacademy.com/angularpractice/shop"));

System.out.println(driver.findElements(By.xpath("//div[@class='card-footer']/button")).size());

List<WebElement> productCount = driver.findElements(By.xpath("//div[@class='card-footer']/button")); //size of the items

for(int i =0;i<productCount.size();i++)



{



productCount.get(i).click();



}



driver.findElement(By.partialLinkText("Checkout")).click();

}



}