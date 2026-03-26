package PageLayer;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class DashBoard 
{
    private WebDriver driver;
    
    private By dashBoard= By.xpath("//h6[.='Dashboard']");
    
    private By profileoption=By.xpath("//span[@class=\'oxd-userdropdown-tab\']");
    
    private By logOut = By.xpath("//a[.='Logout']");
    
    
    public DashBoard(WebDriver driver)
    {
    	this.driver=driver;
    }
    
    public WebElement getDashBoard()
    {
    	WebElement dash = driver.findElement(dashBoard);
    	return dash;
    }
    public void click()
    {
    	driver.findElement(profileoption).click();
    }
    public void ClicklogOut()
    {
    	driver.findElement(logOut).click();
    }
    
	
	
}
