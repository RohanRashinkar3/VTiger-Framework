package practice;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertionPractice {

	@Test
	public void strictLevelSoftAssertion() {
		String expectedName = "Varun";
		String actualName = "Arun";
		System.out.println("Strict level soft assertion starts");
		SoftAssert s = new SoftAssert();
		s.assertEquals(actualName, expectedName);
		System.out.println("Strict level soft assertion ends");
		s.assertAll();
	}
	
	@Test
	public void containsLevelSoftAssertion() {
		String expectedFood="Poha";
		String actualFood="Dosa";
		System.out.println("Contains level soft assertion starts");
		SoftAssert s = new SoftAssert();
		s.assertFalse(actualFood.contains(expectedFood));
		System.out.println("Conatins level soft assertion ends");
		s.assertAll();
	}
}
