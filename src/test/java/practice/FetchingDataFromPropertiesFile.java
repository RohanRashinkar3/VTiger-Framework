package practice;

import genaricUtility.PropertiesUtility;

public class FetchingDataFromPropertiesFile {

	public static void main(String[] args) throws Exception {
		
//		FileInputStream fis = new FileInputStream("C:\\Users\\MOMO\\Desktop\\Selenium 8_30\\TestData.properties");
//		Properties prop = new Properties();
//		prop.load(fis);
//		String Url = prop.getProperty("url");
		
		PropertiesUtility putil = new PropertiesUtility();
		String url = putil.getDataFromProperties("url");
		String username = putil.getDataFromProperties("username");
		String password = putil.getDataFromProperties("password");
		System.out.println(url);
		System.out.println(username);
		System.out.println(password);
//		WebDriver driver = new ChromeDriver();
//		driver.manage().window().maximize();
//		driver.get(url);
	}
}
