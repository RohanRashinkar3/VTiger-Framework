package testCaseRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import genaricUtility.BaseClass;
import objectRepo.CreatingNewLeadPage;
import objectRepo.HomePage;
import objectRepo.LeadsPage;

public class TC_002Test extends BaseClass{

	@Test(groups = {"Regression"})
	public void LE_002() throws EncryptedDocumentException, IOException {
		HomePage hp = new HomePage(driver);
		hp.clickOnLeadsMenu();
		LeadsPage lep = new LeadsPage(driver);
		lep.clickOnCreateNewLeadIcon();
		String lName = eutil.getDataFromExcel("Leads", 4, 1);
		String company = eutil.getDataFromExcel("Leads", 4, 2);
		String title = eutil.getDataFromExcel("Leads", 4, 3);
		String leadSource = eutil.getDataFromExcel("Leads", 4, 4);
		String noOfEmp = eutil.getDataFromExcel("Leads", 4, 5);
		CreatingNewLeadPage cnlp = new CreatingNewLeadPage(driver);
		cnlp.createNewLead(lName, company, title, leadSource, noOfEmp);
	}
}
