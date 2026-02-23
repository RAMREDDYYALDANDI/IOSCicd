package Utils;

import java.util.HashMap;

import io.appium.java_client.ios.IOSDriver;

public class GenericUtils {
	
	 public IOSDriver driver;
	
	public GenericUtils(IOSDriver driver) {
		
		this.driver=driver;
		
	}
	
	
	public void scrollToElement(String label,String containerId,String direction) {
		
		
		 // 1. Find the ScrollView (This works for any iOS page with a list)
		HashMap<String, Object> params = new HashMap<>();
        params.put("elementId", containerId); 
        params.put("predicateString", "label == '" + label + "'");
        //params.put("direction", "down");
       // REMOVE "direction", "down"
        // ADD THIS: It makes the scroll move in BOTH directions automatically
        params.put("direction", direction); // Pass "down" or "up"
        params.put("toVisible", "true"); 
        driver.executeScript("mobile:scroll", params);
	
	}
	}


