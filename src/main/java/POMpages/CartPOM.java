package POMpages;

import java.util.List;

import org.openqa.selenium.By;
import org.testng.Assert;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.ios.IOSDriver;

public class CartPOM {
    public IOSDriver driver;
    public pagePOM productPage;

    public CartPOM(IOSDriver driver,pagePOM productPage) {
        this.driver = driver;
        this.productPage=productPage;
    }
    
    public void Productvalidation()
    {
    	String expected1 = productPage.selectedproducts.get(0);
    	String expected2 = productPage.selectedproducts.get(1);
    	
    	String actual1 = driver.findElement(AppiumBy.accessibilityId(expected1)).getAttribute("label");
        String actual2 = driver.findElement(AppiumBy.accessibilityId(expected2)).getAttribute("label");
        
        Assert.assertEquals(expected1, actual1,"Product 1 mismatch!");
        Assert.assertEquals(expected2, actual2,"Product 2 mismatch!");
        
        System.out.println("✅ Connected Validation Success!");
    	
    }

 
}
