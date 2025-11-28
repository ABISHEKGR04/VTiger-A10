package practice;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssertionPractice {

//	@Test
	public void strictLevelHardAssertion() {
		String exceptedValue="Java";
		String actualValue="Jav";
		System.out.println("Strict level hard assertion starts");
		Assert.assertEquals(actualValue, exceptedValue);
		System.out.println("Strict level hard assertion ends");
	}
	@Test
	public void containsLevelHardAssertion() {
		String exceptedValue="Java";
		String actualValue="Java Selenium";
		System.out.println("Contains level hard assertion starts");
//		Assert.assertEquals(actualValue.contains(exceptedValue),true);
		Assert.assertTrue(actualValue.contains(exceptedValue));
		System.out.println("Contains level hard assertion ends");
	}
}
