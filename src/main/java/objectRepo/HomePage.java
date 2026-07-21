package objectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genaricUtility.SeleniumUtility;

/**
 * This is a Home webpage POM class
 * @author MOMO
 * @version 26-06-25
 */
public class HomePage {

	 @FindBy(xpath = "//td[@class='tabUnSelected']/a[text()='Leads']")
	 private WebElement leadsMenu;
	 
	 @FindBy(xpath = "//a[text()='Contacts']")
	 private WebElement contactsMenu;
	 
	 @FindBy(xpath = "//img[@src='themes/softed/images/user.PNG']")
	 private WebElement accountsIcon;
	 
	 @FindBy(xpath = "//a[text()='Sign Out']")
	 private WebElement signout;
	 
	 public HomePage(WebDriver driver) {
		 PageFactory.initElements(driver, this);
	 }

	 public WebElement getLeadsMenu() {
		 return leadsMenu;
	 }

	 public WebElement getContactsMenu() {
		 return contactsMenu;
	 }

	 public WebElement getAccountsIcon() {
		 return accountsIcon;
	 }

	 public WebElement getSignout() {
		 return signout;
	 }
	 
	 /**
	  * This is a business library to click on Leads Menu
	  */
	 public void clickOnLeadsMenu() {
		 getLeadsMenu().click();
	 }
	 
	 /**
	  * This is a business library to click on Contacts Menu
	  */
	 public void clickOnContactsMenu() {
		 getContactsMenu().click();
	 }
	 
	 /**
	  * This is a business library to perform logout operation
	  * @param driver
	  */
	 public void logoutOperation(WebDriver driver) {
		 SeleniumUtility sutil = new SeleniumUtility();
		 sutil.mouseHovering(driver, getAccountsIcon());
		 getSignout().click();
	 }
}
