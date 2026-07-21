package practice;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import genaricUtility.BaseClass;
import genaricUtility.ExcelUtility;
import genaricUtility.PropertiesUtility;
import genaricUtility.SeleniumUtility;
import objectRepo.CreatingNewLeadPage;
import objectRepo.HomePage;
import objectRepo.LeadsPage;
import objectRepo.LoginPage;

public class TC_001Practice extends BaseClass{

	@Test
	public void createNewLead() throws IOException, InterruptedException {
//		SeleniumUtility sutil = new SeleniumUtility();
//		PropertiesUtility putil = new PropertiesUtility();
//		ExcelUtility eutil = new ExcelUtility();
//		WebDriver driver = new ChromeDriver();
//		sutil.implicitWait(driver, 15);
//		sutil.maximizeWindow(driver);
//		String URL = putil.getDataFromProperties("url");
//		String UN = putil.getDataFromProperties("username");
//		String PWD = putil.getDataFromProperties("password");
//		sutil.accessApplication(driver, URL);
//		LoginPage lp = new LoginPage(driver);
//		lp.loginToApplication(UN, PWD);
		HomePage hp = new HomePage(driver);
		hp.clickOnLeadsMenu();
		LeadsPage leadsPage = new LeadsPage(driver);
		leadsPage.clickOnCreateNewLeadIcon();
		String fName = eutil.getDataFromExcel("Leads", 1, 1);
		String lName = eutil.getDataFromExcel("Leads", 1, 2);
		String company = eutil.getDataFromExcel("Leads", 1, 3);
		CreatingNewLeadPage cnlp = new CreatingNewLeadPage(driver);
		cnlp.createNewLead(fName, lName, company);
//		hp.logoutOperation(driver);
//		sutil.closeBrowser(driver);
	}
}
