package PageModel1;

import org.openqa.selenium.WebElement;

public interface SleniumBase {
	
	void setup();
	void Launchurl(String URL);
	void close();
	void login(String Password,String Username);
	WebElement element(String type,String Value);
}
//test
	