package PageModel1;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Base implements SleniumBase {
	
	WebDriver driver;
	//test

	public void setup() {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(30,TimeUnit.SECONDS);
		
		
	}

	public void Launchurl(String URL) {
		driver.get(URL);
		
		
	}

	public void close() {
		driver.close();
		
		
	}
    public void login(String Password,String Username) {
    	driver.findElement(By.id("user-name")).sendKeys(Username);
    	driver.findElement(By.id("password")).sendKeys(Password);
    	driver.findElement(By.id("login-button")).click();
    	
    }
    public WebElement element(String type,String value) {
    	switch(type) {
    	case "id":
    		return driver.findElement(By.id(value));
    	
    case "name":
		return driver.findElement(By.name(value));
	
    default:
        return null;
    }
    }
}
