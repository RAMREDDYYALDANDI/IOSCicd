package Base;

import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.annotations.BeforeTest;

import POMpages.pagePOM;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;

public class BaseTest {
	protected Properties prop;
	public IOSDriver driver;
	public static pagePOM product;
	
	
	@BeforeTest
	public void setup() throws IOException, URISyntaxException
	{
		prop = new Properties();
		prop.load(getClass().getClassLoader().getResourceAsStream("IOS.properties"));
		System.out.println("Loaded keys: " + prop.keySet());
		System.out.println("APPIUM APP OPENED: [" + prop.getProperty("appiumURL") + "]");
		
		XCUITestOptions option= new XCUITestOptions();
		option.setPlatformName(prop.getProperty("platformName"));
		option.setDeviceName(prop.getProperty("deviceName"));
		option.setPlatformVersion(prop.getProperty("platformVersion"));
		option.setAutomationName(prop.getProperty("automationName"));
		option.setBundleId(prop.getProperty("bundleId"));
		option.setNoReset(Boolean.parseBoolean(prop.getProperty("noReset")));
		
		driver = new IOSDriver(new URI(prop.getProperty("appiumURL")).toURL(),option);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));	
	}
	
	
		public String screenshotfailure(String testcasename,IOSDriver driver) throws IOException
		{
			File source =driver.getScreenshotAs(OutputType.FILE);
			String destination = System.getProperty("user.dir") + "//reports//"+testcasename+".png";
			
			FileUtils.copyFile(source,new File(destination));
			return destination;
		}
	}

