package practice;

import genaricUtility.JavaUtility;

public class JavaUtilityPractice {

	public static void main(String[] args) {
		
		JavaUtility jutil = new JavaUtility();
		int number = jutil.generateRandomNumber(1000);
		String cal = jutil.getCalendarDetails("dd-MM-YYYY hh-mm-ss");
		System.out.println(number);
		System.out.println(cal);
	}
}
