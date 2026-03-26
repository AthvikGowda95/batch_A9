package Generic;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import PageLayer.DashBoard;
import PageLayer.LoginPage;

public class BasePage 
{
	WebDriver driver;
	 DashBoard db;
	
@BeforeMethod
 public void setUp()
 {
	 driver = new ChromeDriver();

	
	driver.manage().window().maximize();
	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	
	LoginPage lp = new LoginPage(driver);
	 db = new DashBoard(driver);
	lp.enterUN("Admin");
	lp.enterPSW("admin123");
	lp.enterLogin();
	 
 }



@AfterMethod

public void tearDown()
{
	
	db.click();
	db.ClicklogOut();
	driver.quit();
}
 
 

}
