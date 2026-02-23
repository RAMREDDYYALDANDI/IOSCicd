package Tests;

import org.testng.annotations.Test;
import Base.BaseTest;

public class productlistselection extends BaseTest {
    
    public productlistselection() {
        super();
    }
    
    @Test
    public void productchecklist() throws InterruptedException {
        // EXACT ACTION: Pass the product name here!
        // This is exactly how you did it in your Android 'productscroll' method.
        product.productscroll("Sauce Labs Fleece Jacket", "down");
        System.out.println("Finished selecting the Jacket successfully.");
        
        product.productscroll("Sauce Labs Onesie", "down");
        System.out.println("the second product is also added success fully Thank YOU so much for this ");
     // CLICK THE CART BUTTON NOW so the app is on the Cart page for the next class
        product.cart(); 
        
        System.out.println("Items added and Cart button clicked.");
        
        
    }
}
