package PageClass;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Loginpage {
	
	WebDriver driver;
	
	public void openURL() {
	  System.setProperty("webdriver.chrome.driver", "D:\\Deepak Data\\Personal DOc\\Java Program\\chromedriver-win64 (3)\\chromedriver-win64\\chromedriver.exe");
	  driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
	  driver.get("https://www.facebook.com/");
	}
	
	public void enterUsername() {
		driver.findElement(By.id("email")).sendKeys("Deepak@gmail.com");
	}
	
	public void enterPassword() {
		driver.findElement(By.id("pass")).sendKeys("12345");
	}
	
	public void clickLoginButton() {
		System.out.println("Login button Clicked");
	}
	
	public void verifyLogin() {
		System.out.println("Verified Login");
	}

}
