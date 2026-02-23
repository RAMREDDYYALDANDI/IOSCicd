package Tests;

import org.testng.annotations.Test;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Base.BaseTest;
import POMpages.LandingPOM;
import Utils.Jsonreader;

public class LandingTest extends BaseTest{
	
	public LandingPOM lanpom;
	public LandingTest()
	{
		super();
	}
	
	@DataProvider(name = "logindata")
	public Object[][] login() throws IOException
	{
		Jsonreader json = new Jsonreader();
		List<HashMap<String,String>> data = json.getdata();
		Object[][] obj = new Object[data.size()][1];
		
		for(int i=0;i<data.size();i++)
		{
			obj[i][0] = data.get(i);
		}return obj;
	}
	@Test(dataProvider ="logindata")
	public void logintest(HashMap<String,String>input) 
	{
		lanpom = new LandingPOM(driver);
		String username = input.get("username");
		String password = input.get("password");
		lanpom.username(username, password);
		lanpom.loginbutton();
		//logic:If the user logic is correct 
		if(username.equals("standard_user"))
		{
		    // Catch the returned object into the static variable
		    product = lanpom.main(); 
		    System.out.println("Success login for this user: " + username);
		}else {
			lanpom.errorvalidation();// Validate error message for bad users
			System.out.println("Error validation for error:" + username);
		}
	}

}
