package practice;

import org.testng.Assert;
import org.testng.annotations.Ignore;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(genaricUtility.ListenersImplementation.class)
public class TestNGPractice {

//	@Ignore
	@Test(priority = 'k')
	public void bashaWakes() {
//		Assert.fail();
		System.out.println("Good Morning Varsha");
	}
	
	@Test(priority = 2, dependsOnMethods = {"bashaWakes"})
	public void bashaEats() {
		System.out.println("I Love Biriyani!!!!!");
	}
	
//	@Ignore
	@Test(priority = 2, invocationCount = 1)
	public void bashaRuns() {
		System.out.println("Faaaaaaaaaahhhhhhhh");
	}
	
	@Test(priority = -4)	//enabled = false
	public void bashaSleeps() {
		System.out.println("Miss You Varsha");
	}
	
}
