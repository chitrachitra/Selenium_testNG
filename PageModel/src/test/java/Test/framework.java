package Test;
import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import PageModel1.Base;
import PageModel1.SleniumBase;
public class framework extends Base {
	//test
	public static void main(String[] args)
	{
		ExtentSparkReporter Reporter=new ExtentSparkReporter("./TestReport.html");
		ExtentReports extent =new ExtentReports();
		extent.attachReporter(Reporter);
		ExtentTest test=extent.createTest("Test");
		test.assignAuthor("Chitra R");
		test.assignCategory("Smoke");
		SleniumBase Base=new Base();
		Base.setup();
		Base.Launchurl("https://www.saucedemo.com/?utm_source=chatgpt.com");
		Base.element("id", "user-name").sendKeys("standard_user");
		Base.element("id", "password").sendKeys("secret_sauce");
		 Base.element("id", "login-button")
         .click();
		test.pass("Login test passed");
		extent.flush();
		System.out.println("Test generated");
		
		
		
		//SleniumBase Base=new Base();
		//Base.setup();
       // Base.Launchurl("https://www.saucedemo.com/?utm_source=chatgpt.com");
        //Base.login("secret_sauce","standard_user");
		
	}
	
 
}
