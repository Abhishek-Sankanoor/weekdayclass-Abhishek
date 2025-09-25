package Page_object;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePageObject {
	
	@FindBy(xpath="//h1[.='Logged In Successfully']")
	private WebElement text;
	
	@FindBy(xpath="//p[.='Congratulations student. You successfully logged in!']")
	private WebElement text1;
	
	@FindBy(xpath="//a[.='Log out']")
	private WebElement logoutButton;
	
	public HomePageObject(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}
	public void clickLogout()
	{
		logoutButton.click();
	}
	
	public String getfirsttext()
	{
		return text.getText();
	}
	
	public String getsecondtext()
	{
		return text1.getText();
	}

}
