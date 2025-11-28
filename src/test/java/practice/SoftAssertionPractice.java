package practice;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertionPractice {

	@Test
	public void strictLevelSoftAssertion() {
		String expectedValue="Selenium";
		String actualValue="Java Selenium";
		System.out.println("Strict level soft Assertion starts");
		SoftAssert s=new SoftAssert();
		s.assertEquals(actualValue.contains(expectedValue), false);
		System.out.println("Strivt level soft assertion ends");
		s.assertAll();
	}
	
	@Test
	public void containsLevelSoftAssertion() {
		String exceptedValue="Sam";
		String actualValue="Samantha";
		System.out.println("Contains level soft Assertion starts");
		SoftAssert s=new SoftAssert();
//		s.assertNotEquals(actualValue, exceptedValue);
		s.assertFalse(actualValue.contains(exceptedValue));
		System.out.println("Contains level soft Assertion ends");
		s.assertAll();
	}
}
