package practice;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import genaricUtility.PropertiesUtility;
import genaricUtility.SeleniumUtility;
import objectRepo.CreatingNewLeadPage;
import objectRepo.HomePage;
import objectRepo.LeadsPage;
import objectRepo.LoginPage;

//POM class practice
public class Scenario_52_Vtiger_Username {
	
//	@FindBy(name = "user_name") 
//	WebElement usernameTF;
//	
//	public Scenario_52_Vtiger_Username(WebDriver driver) {
//		PageFactory.initElements(driver, this);
//	}

	public static void main(String[] args) throws IOException, InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		SeleniumUtility sutil = new SeleniumUtility();
		PropertiesUtility putil = new PropertiesUtility();
		String url = putil.getDataFromProperties("url");
		String UN = putil.getDataFromProperties("username");
		String PWD = putil.getDataFromProperties("password");
		sutil.implicitWait(driver, 15);
		sutil.maximizeWindow(driver);
		sutil.accessApplication(driver, url);
//		WebElement userNameTF = driver.findElement(By.xpath("//input[@type='text']"));
		
//		Scenario_52_Vtiger_Username s = new Scenario_52_Vtiger_Username(driver);
//		s.usernameTF.sendKeys(UN);
		
//		driver.navigate().refresh();
//		sutil.refreshWebpage(driver);
//		s.usernameTF.sendKeys(PWD);
		
		LoginPage lp = new LoginPage(driver);
		lp.loginToApplication(UN, PWD);
		
		HomePage hp = new HomePage(driver);
//		hp.logoutOperation(driver);
		
		hp.clickOnLeadsMenu();
		
		LeadsPage lep = new LeadsPage(driver);
		lep.clickOnCreateNewLeadIcon();
		
//		Thread.sleep(5000);
//		driver.quit();
	}
}
