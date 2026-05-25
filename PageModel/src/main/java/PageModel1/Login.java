package PageModel1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Login {
	
	WebDriver driver;
	//Locators 
	//test
	 public Login(WebDriver driver) {
	        this.driver = driver;
	    }
	
	By Username=By.name("username");
	By Password =By.name("password");
	By click=By.xpath("//button[@type='submit']");
	
	public void enterusername(String Username)
	{
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys(Username);
	}
	public void enterPassword(String Password)
	{
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys(Password);
	}
	public void loginclick()
	{
		driver.findElement(By.xpath("//button[@type='submit']")).click();
	}
	public void login(String usernmae,String password) {
		enterusername(usernmae);
		enterPassword(password);
		loginclick();
	}

}
