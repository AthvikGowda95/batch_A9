package PageLayer;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage
{
	private WebDriver driver;
	
	private By usn = By.name("username");
	private By psw = By.name("password");
	
	private By login =By.xpath("//button[.=' Login ']");
	
	
	public LoginPage(WebDriver driver)
	{
		this.driver=driver;
	}
	
	public void enterUN(String text)
	{
		driver.findElement(usn).sendKeys(text);
	}

	public void enterPSW(String text)
	{
		driver.findElement(psw).sendKeys(text);
	}

	public void enterLogin()
	{
		driver.findElement(login).click();
	}

}
