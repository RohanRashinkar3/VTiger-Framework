package objectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genaricUtility.SeleniumUtility;

/**
 * This is a Creating New Lead WebPage POM class
 * 
 * @author MOMO
 * @version 26-06-25
 */
public class CreatingNewLeadPage {

	@FindBy(name = "salutationtype")
	private WebElement salutationTypeDropdown;

	@FindBy(xpath = "//input[@name='firstname']")
	private WebElement firstNameTextField;

	@FindBy(xpath = "//input[@name='lastname']")
	private WebElement lastNameTextField;

	@FindBy(name = "company")
	private WebElement companyTextField;

	@FindBy(id = "designation")
	private WebElement titleTextField;

	@FindBy(name = "leadsource")
	private WebElement leadSourceDropdown;

	@FindBy(name = "noofemployees")
	private WebElement noOfEmployeesTextField;

	@FindBy(id = "mobile")
	private WebElement mobileTextField;

	@FindBy(name = "email")
	private WebElement emailTextField;

	@FindBy(id = "city")
	private WebElement cityTextField;

	@FindBy(xpath = "//input[@id='state']")
	private WebElement stateTextField;

	@FindBy(name = "country")
	private WebElement countryTextField;

	@FindBy(xpath = "//input[@type='submit']")
	private WebElement saveButton;

	public CreatingNewLeadPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getSalutationTypeDropdown() {
		return salutationTypeDropdown;
	}

	public WebElement getFirstNameTextField() {
		return firstNameTextField;
	}

	public WebElement getLastNameTextField() {
		return lastNameTextField;
	}

	public WebElement getCompanyTextField() {
		return companyTextField;
	}

	public WebElement getTitleTextField() {
		return titleTextField;
	}

	public WebElement getLeadSourceDropdown() {
		return leadSourceDropdown;
	}

	public WebElement getNoOfEmployeesTextField() {
		return noOfEmployeesTextField;
	}

	public WebElement getMobileTextField() {
		return mobileTextField;
	}

	public WebElement getEmailTextField() {
		return emailTextField;
	}

	public WebElement getCityTextField() {
		return cityTextField;
	}

	public WebElement getStateTextField() {
		return stateTextField;
	}

	public WebElement getCountryTextField() {
		return countryTextField;
	}

	public WebElement getSaveButton() {
		return saveButton;
	}

	/**
	 * This is a business library to create new lead
	 * 
	 * @param fName
	 * @param lName
	 * @param company
	 */
	public void createNewLead(String fName, String lName, String company) {
		getFirstNameTextField().sendKeys(fName);
		getLastNameTextField().sendKeys(lName);
		getCompanyTextField().sendKeys(company);
		getSaveButton().click();
	}

	/**
	 * This is a business library to create new lead
	 * 
	 * @param lName
	 * @param company
	 * @param title
	 * @param leadSource
	 * @param noOfEmployees
	 */
	public void createNewLead(String lName, String company, String title, String leadSource, String noOfEmployees) {
		getLastNameTextField().sendKeys(lName);
		getCompanyTextField().sendKeys(company);
		getTitleTextField().sendKeys(title);
		new SeleniumUtility().selectOptionByValue(getLeadSourceDropdown(), leadSource);
		getNoOfEmployeesTextField().sendKeys(noOfEmployees);
		getSaveButton().click();
	}

	/**
	 * This is a business library to create new lead
	 * 
	 * @param lName
	 * @param company
	 * @param mobile
	 * @param email
	 * @param city
	 * @param state
	 * @param country
	 */
	public void createNewLead(String lName, String company, String mobile, String email, String city, String state,
			String country) {
		getLastNameTextField().sendKeys(lName);
		getCompanyTextField().sendKeys(company);
		getMobileTextField().sendKeys(mobile);
		getEmailTextField().sendKeys(email);
		getCityTextField().sendKeys(city);
		getStateTextField().sendKeys(state);
		getCountryTextField().sendKeys(country);
		getSaveButton().click();
	}

}
