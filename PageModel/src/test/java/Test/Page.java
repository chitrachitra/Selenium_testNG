package Test;
import java.io.IOException;
import PageModel1.ExcelDatas;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import PageModel1.Login;

public class Page extends OpenBrowser {
	//test
	
	
	@DataProvider(name="Logindata")
	public Object[][] logs() throws IOException{
		return ExcelDatas.data1();
		
	}
	@Test(dataProvider = "Logindata")
	public void loginpage(String Username,String Password)
	{
		Login ip=new Login(driver);
		ip.login(Username, Password);
		
		
	}

}

