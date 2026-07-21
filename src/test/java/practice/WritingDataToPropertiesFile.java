package practice;

import genaricUtility.PropertiesUtility;

public class WritingDataToPropertiesFile {

	public static void main(String[] args) throws Exception {
		
		System.out.println("Start");
//		FileInputStream fis = new FileInputStream("C:\\Users\\MOMO\\Desktop\\Selenium 8_30\\TestData.properties");
//		Properties prop = new Properties();
//		prop.load(fis);
//		prop.setProperty("email", "robin123@gmail.com");
//		FileOutputStream fos = new FileOutputStream("C:\\Users\\MOMO\\Desktop\\Selenium 8_30\\TestData.properties");
//		prop.store(fos, "email is updated");
		
		PropertiesUtility putil = new PropertiesUtility();
		putil.writeDataToProperties("phone", "98765432109", "Phone num is updated");
		System.out.println("End");
	}
}
