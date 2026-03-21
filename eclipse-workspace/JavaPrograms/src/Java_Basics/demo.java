package s6_TestNG;

import org.testng.annotations.Test;

//URL
//login
//logout

public class demo
{
	@Test (priority = 1)
	void url()
	{
		System.out.println("Navigate to URL...");
	}
	
	@Test (priority = 2)
	void login()
	{
		System.out.println("Login into application...");
	}
	
	@Test (priority = 3)
	void logout()
	{
		System.out.println("Logout from application...");
	}
	
	
}
