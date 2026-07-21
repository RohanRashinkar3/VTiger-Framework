package testCaseRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import genaricUtility.BaseClass;
import objectRepo.ContactsPage;
import objectRepo.CreatingNewContactPage;
import objectRepo.HomePage;

public class TC_004 extends BaseClass{

	@Test(groups = {"Smoke"})
	public void CON_001() throws EncryptedDocumentException, IOException {
		HomePage hp = new HomePage(driver);
		hp.clickOnContactsMenu();
		ContactsPage cp = new ContactsPage(driver);
		cp.clickOnCreateNewContactIcon();
		String fName = eutil.getDataFromExcel("Contacts", 1, 1);
		String lName = eutil.getDataFromExcel("Contacts", 1, 2);
		String title = eutil.getDataFromExcel("Contacts", 1, 3);
		CreatingNewContactPage cncp = new CreatingNewContactPage(driver);
		cncp.createNewContact(fName, lName, title);
	}
	
	@Test
	public void sample() {
		String value = System.getProperty("user");
		System.out.println(value);
	}
}
