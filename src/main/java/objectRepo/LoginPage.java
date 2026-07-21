package objectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * This is a Login webpage POM class
 * @author MOMO
 * @version 26-06-24
 */
public class LoginPage {

	//Locating the WebElement
	
	@FindBy(name = "user_name") 
	private WebElement usernameTextField;
	
	@FindBy(xpath = "//input[@name='user_password']") 
	private WebElement passwordTextField;
	
	@FindBy(xpath = "//input[@id='submitButton']") 
	private WebElement loginButton;
	
	
	//Initializing the WebElement
	
	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	
	//Getter Methods

	public WebElement getUsernameTextField() {
		return usernameTextField;
	}

	public WebElement getPasswordTextField() {
		return passwordTextField;
	}

	public WebElement getLoginButton() {
		return loginButton;
	}
	
	
	//Utilization
	
	public void loginToApplication(String UN, String PWD) {
		getUsernameTextField().sendKeys(UN);
		getPasswordTextField().sendKeys(PWD);
		getLoginButton().click();
	}
}
