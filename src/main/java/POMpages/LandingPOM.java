package POMpages;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;
import org.testng.Assert;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.ios.IOSDriver;

public class LandingPOM {
	
	private IOSDriver driver;
	
	public LandingPOM(IOSDriver driver)
	{
		this.driver=driver;
	}
	
	By username = AppiumBy.iOSNsPredicateString("name == 'test-Username'");
	By password = AppiumBy.iOSClassChain("**/XCUIElementTypeSecureTextField[`name == 'test-Password'`]");
	By login = AppiumBy.accessibilityId("test-LOGIN");
	By error = AppiumBy.iOSNsPredicateString("name == 'test-Error message1'");
	By mainpage =AppiumBy.accessibilityId("test-Cart");
	public void username(String user,String Pass)
	{
		driver.findElement(username).clear();
		driver.findElement(username).sendKeys(user);
		driver.findElement(password).clear();
		driver.findElement(password).sendKeys(Pass);
	}
	public void loginbutton()
	{
		driver.findElement(login).click();
	}
	public void errorvalidation()
	{
		String errormessage =driver.findElement(error).getText();
		System.out.println("the error message is displayed: " + errormessage);
		Assert.assertEquals("Username and password do not match any user in this service.", errormessage);
	}
	
	public pagePOM main() {
		
		boolean ismainpage = driver.findElement(mainpage).isDisplayed();
		Assert.assertTrue(ismainpage);
		return new pagePOM(driver);
		
	}

}
