package genericUtilities;

import java.sql.Driver;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

public class BaseConfiguration {
     
	public WebDriver driver;
	public static WebDriver stdriver;
	WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10l));
	
	@BeforeClass
	public void BrowserSetUp() {
		driver =new ChromeDriver();
		stdriver.get("https://demowebshop.tricentis.com/");
		stdriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20l));
		stdriver =driver;	
	}
	@BeforeMethod
	public void login() {
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@class='ico-login']")));
		WebElement loginlink = driver.findElement(By.xpath("//a[@class='ico-login']"));
		loginlink.click();
		
		WebElement emailtextfield = driver.findElement(By.xpath("//a[@class='ico-login']"));
		emailtextfield.sendKeys("");
		
		WebElement passwordtextfield = driver.findElement(By.xpath("//input[@id='Password']"));
		passwordtextfield.sendKeys("");
		
		
		WebElement loginbutton = driver.findElement(By.xpath("//input[@class='button-1 login-button']"));
		loginbutton.click();
		
		Reporter.log("login successfuly",true);
	}
	@AfterMethod
	public void logout() {
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@class='ico-logout']")));
		WebElement logoutbutton= driver.findElement(By.xpath("//a[@class='ico-logout']"));
		logoutbutton.click();
		
		
	 Reporter.log("logout successfuly",true);
	}
	
 	@AfterClass
 	public void BrowserTerminated() {
          stdriver.close();
 	}	
 
	
	
	
	}


