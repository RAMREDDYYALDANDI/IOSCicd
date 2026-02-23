package Tests;

import org.testng.annotations.Test;

import Base.BaseTest;

///THIS PAGE IS NOT WORKING DUE TO SOME REASON'S WE NEED TO FIX WHEN WE HAVE TIME AND THE REMAINING THINGS WE ARE DOING LIKE ITEST AND SCREENSHOT FAILURE AND THE GIT HUB AND THE CI/CD INTEGRATION '


public class CartTest extends BaseTest{
	
	public CartTest()
	{
		super();
	}
	
	@Test
	 public void validateCartItems() {
		
		
		
// 1. DO NOT add products here (they are already added by your first test)
        
        // 2. Just click the cart and validate the items that are ALREADY there
        product.cart().Productvalidation();
        
        System.out.println("✅ Validation successful using existing data from Product Page.");
    }
	}


