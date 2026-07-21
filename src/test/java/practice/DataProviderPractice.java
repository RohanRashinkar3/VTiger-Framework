package practice;

import java.io.IOException;
import java.util.HashMap;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import genaricUtility.PropertiesUtility;
import genaricUtility.SeleniumUtility;
import objectRepo.LoginPage;

public class DataProviderPractice {

	@Test(dataProvider = "loginData", dataProviderClass = genaricUtility.DataProviderUtility.class)
	public void demo(HashMap<String, String> h) throws IOException {
//	public void demo(String UN, String PWD) throws IOException {
	SeleniumUtility sutil = new SeleniumUtility();
	PropertiesUtility putil = new PropertiesUtility();
	WebDriver driver = new ChromeDriver();
	sutil.maximizeWindow(driver);
	sutil.implicitWait(driver, 15);
	String URL = putil.getDataFromProperties("url");
	sutil.accessApplication(driver, URL);
	LoginPage lp = new LoginPage(driver);
	lp.loginToApplication(h.get("username"),h.get("password"));
//	lp.loginToApplication(UN, PWD);
	}
	
	@DataProvider(name = "gatData")
	public Object[][] data() {
		Object obj[][]= {{"admin","admin"},{"admin123","admin666"},{"aafgk","asdhfy"}};
		return obj;
	}
}
