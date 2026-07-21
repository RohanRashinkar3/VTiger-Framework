package practice;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import genaricUtility.ExcelUtility;
import genaricUtility.PropertiesUtility;
import genaricUtility.SeleniumUtility;
import objectRepo.CreatingNewLeadPage;
import objectRepo.HomePage;
import objectRepo.LeadsPage;
import objectRepo.LoginPage;

public class CreatingNewLeadPractice {

	public static void main(String[] args) throws IOException, InterruptedException {
		
		PropertiesUtility putil = new PropertiesUtility();
		String URL = putil.getDataFromProperties("url");
		String UN = putil.getDataFromProperties("username");
		String PWD = putil.getDataFromProperties("password");
		SeleniumUtility sutil = new SeleniumUtility();
		
		WebDriver driver = new ChromeDriver();
		sutil.implicitWait(driver, 15);
		sutil.maximizeWindow(driver);
		sutil.accessApplication(driver, URL);
		
		LoginPage linp = new LoginPage(driver);
		linp.loginToApplication(UN, PWD);
		
		HomePage hp = new HomePage(driver);
		hp.clickOnLeadsMenu();
		
		LeadsPage lp = new LeadsPage(driver);
		lp.clickOnCreateNewLeadIcon();
		
		ExcelUtility eutil = new ExcelUtility();
//		String fName = eutil.getDataFromExcel("Leads", 1, 1);
//		String lName = eutil.getDataFromExcel("Leads", 1, 2);
//		String company = eutil.getDataFromExcel("Leads", 1, 3);
		
//		String lName = eutil.getDataFromExcel("Leads", 4, 1);
//		String company = eutil.getDataFromExcel("Leads", 4, 2);
//		String title = eutil.getDataFromExcel("Leads", 4, 3);
//		String leadSource = eutil.getDataFromExcel("Leads", 4, 4);
//		String noOfEmployees = eutil.getDataFromExcel("Leads", 4, 5);
		
		String lName = eutil.getDataFromExcel("Leads", 7, 1);
		String company = eutil.getDataFromExcel("Leads", 7, 2);
		String mobile = eutil.getDataFromExcel("Leads", 7, 3);
		String email = eutil.getDataFromExcel("Leads", 7, 4);
		String city = eutil.getDataFromExcel("Leads", 7, 5);
		String state = eutil.getDataFromExcel("Leads", 7, 6);
		String country = eutil.getDataFromExcel("Leads", 7, 7);
		
		CreatingNewLeadPage cnlp = new CreatingNewLeadPage(driver);
//		cnlp.createNewLead(fName, lName, company);
//		cnlp.createNewLead(lName, company, title, leadSource, noOfEmployees);
		cnlp.createNewLead(lName, company, mobile, email, city, state, country);
		
		Thread.sleep(5000);
//		driver.quit();
	}
}
