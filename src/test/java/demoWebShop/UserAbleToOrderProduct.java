package demoWebShop;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.v141.page.model.WebAppManifest;

public class UserAbleToOrderProduct {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		String title =driver.getTitle();
		if(title.equals("Demo Web Shop")) {
			System.out.println("Welcome Page-verified using title:Pass");
		}else {
			System.out.println("Welcome Page-verified using title:Fail");
		}
		
		
		
		WebElement loginLink = driver.findElement(By.className("ico-login"));
		loginLink.click();
		WebElement emailtestfield = driver.findElement(By.id("Email"));
		emailtestfield.sendKeys("ready@gmail.com");
		
		WebElement passwordtestfield = driver.findElement(By.id("Password"));
		passwordtestfield.sendKeys("password");
		
		
		WebElement login = driver.findElement(By.className("login-button"));
		login.click();
	WebElement searchbar =driver.findElement(By.id("small-searchterms"));	
	searchbar.click();
	searchbar.sendKeys("computer");
	
	WebElement searchbutton = driver.findElement(By.className("search-box-button"));
	searchbutton.click();
	WebElement computerproduct = driver.findElement(By.xpath("//a[@href='/build-your-own-expensive-computer-2' and @title='Show details for Build your own expensive computer']"));
	computerproduct.click();
	
	//div[@class='product-sorting']
	
	//input[@class='input_error form_input' and @id='user-name']

	}

}
