package practice;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssertionPractice {

	@Test
	public void strictLevelHardAssertion() {
		String expectedName = "Rahul";
		String actualName ="Varun";
		System.out.println("Strict level hard assertion starts");
		Assert.assertEquals(actualName, expectedName);
		System.out.println("Strict level hard assertion ends");
	}
	
	@Test
	public void containsLevelHardAssertion() {
		String expectedValue = "don";
		String actualValue = "London";
		System.out.println("Contains level hard assertion starts");
		Assert.assertTrue(actualValue.contains(expectedValue), "Actual value does not conatins expected value");
		System.out.println("Contains level hard assertion ends");
	}
}
