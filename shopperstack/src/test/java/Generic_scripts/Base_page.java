package Generic_scripts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import Page_object.HomePageObject;
import Page_object.LoginPageObject;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Base_page {
	
	public WebDriver driver;
	public HomePageObject hp;
	@BeforeClass
	public void launchbrowser()
	{
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
	}
	@BeforeMethod
	public void launchApplication()
	{
		driver.get("https://practicetestautomation.com/practice-test-login/");
		login();
		hp = new HomePageObject(driver);

	}
	
	public void login()
	{
		LoginPageObject lp=new LoginPageObject(driver);
		lp.enterusn("student");
		lp.enterpsw("Password123");
		lp.clicklogin();		
	}
	@AfterMethod
	public void logout()
	{
		System.out.println("--------------------------------------");
		hp.getfirsttext();
	    hp.getsecondtext();	
	    hp.clickLogout();
	}
	@AfterClass
	public void Closebrowser()
	{
		driver.close();
	}

}
