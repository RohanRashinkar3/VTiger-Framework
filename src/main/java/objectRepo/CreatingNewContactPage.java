package objectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * This is a creating new contact webpage POM class
 */
public class CreatingNewContactPage {

	@FindBy(xpath = "//input[@name='firstname']")
	private WebElement firstNameTextField;

	@FindBy(xpath = "//input[@name='lastname']")
	private WebElement lastNameTextField;

	@FindBy(xpath = "//input[@id='title']")
	private WebElement titleTextField;

	@FindBy(xpath = "//input[@name='department']")
	private WebElement departmentTextField;

	@FindBy(xpath = "//input[@name='email']")
	private WebElement emailTextField;

	@FindBy(xpath = "//input[@name='mobile']")
	private WebElement mobileTextField;

	@FindBy(xpath = "//input[@name='mailingcity']")
	private WebElement mailingCityTextField;

	@FindBy(xpath = "//input[@name='mailingstate']")
	private WebElement mailingStateTextField;

	@FindBy(xpath = "//input[@name='mailingcountry']")
	private WebElement mailingCountryTextField;

	@FindBy(xpath = "//input[@type='submit']")
	private WebElement saveButton;

	public CreatingNewContactPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getFirstNameTextField() {
		return firstNameTextField;
	}

	public WebElement getLastNameTextField() {
		return lastNameTextField;
	}

	public WebElement getTitleTextField() {
		return titleTextField;
	}

	public WebElement getDepartmentTextField() {
		return departmentTextField;
	}

	public WebElement getEmailTextField() {
		return emailTextField;
	}

	public WebElement getMobileTextField() {
		return mobileTextField;
	}

	public WebElement getMailingCityTextField() {
		return mailingCityTextField;
	}

	public WebElement getMailingStateTextField() {
		return mailingStateTextField;
	}

	public WebElement getMailingCountryTextField() {
		return mailingCountryTextField;
	}

	public WebElement getSaveButton() {
		return saveButton;
	}

	/**
	 * This is a business library to create new contact
	 * 
	 * @param fName
	 * @param lName
	 * @param title
	 */
	public void createNewContact(String fName, String lName, String title) {
		getFirstNameTextField().sendKeys(fName);
		getLastNameTextField().sendKeys(lName);
		getTitleTextField().sendKeys(title);
		getSaveButton().click();
	}

	/**
	 * This is a business library to create new contact
	 * 
	 * @param lName
	 * @param department
	 * @param email
	 * @param mobile
	 */
	public void createNewContact(String lName, String department, String email, String mobile) {
		getLastNameTextField().sendKeys(lName);
		getDepartmentTextField().sendKeys(department);
		getEmailTextField().sendKeys(email);
		getMobileTextField().sendKeys(mobile);
		getSaveButton().click();
	}

	/**
	 * This is a business library to create new contact
	 * 
	 * @param lName
	 * @param title
	 * @param email
	 * @param mailingCity
	 * @param mailingState
	 * @param mailingCountry
	 */
	public void createNewContact(String lName, String title, String email, String mailingCity, String mailingState,
			String mailingCountry) {
		getLastNameTextField().sendKeys(lName);
		getTitleTextField().sendKeys(title);
		getEmailTextField().sendKeys(email);
		getMailingCityTextField().sendKeys(mailingCity);
		getMailingStateTextField().sendKeys(mailingState);
		getMailingCountryTextField().sendKeys(mailingCountry);
		getSaveButton().click();
	}

}
