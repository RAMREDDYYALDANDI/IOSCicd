package POMpages;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import Utils.GenericUtils;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.ios.IOSDriver;

public class pagePOM {
    public IOSDriver driver;
    public GenericUtils scrollfunction; // This is your 'Guesters' equivalent
    public WebDriverWait wait;
    public List<String> selectedproducts = new ArrayList<>();
    
    public pagePOM(IOSDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        // FIX: Pass the driver here just like you did in Android
        this.scrollfunction = new GenericUtils(driver); 
    }

    By mainpage = By.xpath("//XCUIElementTypeStaticText[@name='PRODUCTS']");
    By productList = AppiumBy.accessibilityId("test-Item");
    By addtocart = AppiumBy.accessibilityId("test-ADD TO CART");
    By scrollView = AppiumBy.className("XCUIElementTypeScrollView"); // Define it here

    By cartClassChain = AppiumBy.iOSClassChain("**/XCUIElementTypeOther[`name == 'test-Cart'`]/XCUIElementTypeOther");


    
    // This matches your Android 'productscroll' logic EXACTLY
    public void productscroll(String productName,String direction) {
    	// 1. GET THE ID FROM THE SCROLLVIEW LOCATOR
        // This is the "ContainerId" your Utils is asking for
        String scrollerId = ((org.openqa.selenium.remote.RemoteWebElement) 
                              driver.findElement(scrollView)).getId();

     // Pass the direction you want
        scrollfunction.scrollToElement(productName, scrollerId, direction);
        
        try{Thread.sleep(1000);}catch(Exception e) {};

        // 4. YOUR ORIGINAL WORKING LOGIC: Find the lists FRESH after the scroll
        List<WebElement> products = driver.findElements(productList);
        
        //List<WebElement> buttons = driver.findElements(addtocart);
        boolean found = false;

        for(int i = 0; i < products.size(); i++) {
            String actualproductname = products.get(i).getAttribute("label");
            
            if(actualproductname !=null && actualproductname.contains(productName)) {
            	System.out.println("CORRECT Match: " + productName);
                selectedproducts.add(productName);
                
                // 3. Click the button INSIDE this specific box
                products.get(i).findElement(addtocart).click();
                System.out.println("CLICKED: " + productName);
                found = true;
                break; // MUST BREAK HERE
            }
        }
        if(!found) {
        	Assert.fail("Could not find or click product: " + productName);
        }
       
    }
    public CartPOM cart() {
    	// 1. Simple Wait: Wait for the button to be ready
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(cartClassChain));
        
        // 2. Simple Click: No extra scripts, just the direct command
        btn.click();
        
        System.out.println("✅ Cart Button Clicked Directly.");
        
        // 3. Return the connected CartPOM (Using 'this' like you already set up)
        return new CartPOM(driver, this);
    }

}
