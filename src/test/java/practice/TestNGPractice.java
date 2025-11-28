package practice;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

//@Listeners(genericUtility.ListenersImplementation.class)
public class TestNGPractice {
	@Test(priority = 2)
	public void createUser() {
//		Assert.fail();
		System.out.println("User Created");
	}
	
	@Test(priority = 1,dependsOnMethods = {"deleteUser"})
	public void modifyUser() {
		System.out.println("User Modified");
	}
	
	@Test(priority=3)
	public void deleteUser() {
		System.out.println("User Deleted");
	}
}
