package genaricUtility;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import com.google.common.io.Files;

/**
 * This is a utility class which stores functionality from selenium library
 */
public class SeleniumUtility {

	/**
	 * This is a generic method to access a web application
	 * @param driver
	 * @param Url
	 */
	public void accessApplication(WebDriver driver, String Url) {
		driver.get(Url);
	}
	
	/**
	 * This is a generic method to maximize the browser
	 * @param driver
	 */
	public void maximizeWindow(WebDriver driver) {
		driver.manage().window().maximize();
	}
	
	/**
	 * This is a generic method to provide an implicit wait
	 * @param driver
	 * @param maxTime
	 */
	public void implicitWait(WebDriver driver, int maxTime) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(maxTime));
	}
	
	/**
	 * This is a generic method to close the browser
	 * @param driver
	 */
	public void closeBrowser(WebDriver driver) {
		driver.quit();
	}
	
	/**
	 * This is a generic method to refresh the webpage
	 * @param driver
	 */
	public void refreshWebpage(WebDriver driver) {
		driver.navigate().refresh();
	}
	
	/////////////DropDown///////////////
	
	/**
	 * This is a generic method to select an option in dropdown by value attribute
	 * @param dropdownElement
	 * @param value
	 */
	public void selectOptionByValue(WebElement dropdownElement,String value) {
		Select s = new Select(dropdownElement);
		s.selectByValue(value);
	}
	
	/**
	 * This is a generic method to select an option in dropdown by index
	 * @param dropdownElement
	 * @param index
	 */
	public void selectOptionByIndex(WebElement dropdownElement, int index) {
		Select s = new Select(dropdownElement);
		s.selectByIndex(index);
	}
	
	
	////////////Mouse Actions//////////////
	
	/**
	 * This is a generic method to perform mouse hovering action on a webelement
	 * @param driver
	 * @param element
	 */
	public void mouseHovering(WebDriver driver, WebElement element) {
		new Actions(driver).moveToElement(element).perform();
	}
	
	/**
	 * This is a generic method to perform right click action on a webelement
	 * @param driver
	 * @param element
	 */
	public void rightClick(WebDriver driver, WebElement element) {
		new Actions(driver).contextClick().perform();
	}
	
	/**
	 * This is a generic method to scroll the web page to a webelement
	 * @param driver
	 * @param element
	 */
	public void scrollWebpage(WebDriver driver, WebElement element) {
		new Actions(driver).scrollToElement(element).perform();
	}
	
	
	////////////Alert////////////
	
	/**
	 * This is a generic method to accept the alert popup
	 * @param driver
	 */
	public void acceptAlert(WebDriver driver) {
		driver.switchTo().alert().accept();
	}
	
	/**
	 * This is a generic method to dismiss the alert popup
	 * @param driver
	 */
	public void cancelAlert(WebDriver driver) {
		driver.switchTo().alert().dismiss();
	}
	
	////////////Frames///////////////
	
	/**
	 * This is a generic method to switch the control in a frame using frameIndex
	 * @param driver
	 * @param Index
	 */
	public void switchToFrameUsingIndex(WebDriver driver, int Index) {
		driver.switchTo().frame(Index);
	}
	
	/**
	 * This is a generic method to switch the control in a frame using frameName Or Id
	 * @param driver
	 * @param nameOrId
	 */
	public void switchToFrameUsingNameOrId(WebDriver driver, String nameOrId) {
		driver.switchTo().frame(nameOrId);
	}
	
	///////////File Upload////////////
	
	/**
	 * This is a generic method to upload a file to the webpage
	 * @param fileUploadEle
	 * @param filePath
	 */
	public void uploadFile(WebElement fileUploadEle, String filePath) {
		fileUploadEle.sendKeys(filePath);
	}
	
	///////////Multiple Windows////////////
	
	/**
	 * This is a generic method to switch the control to second tab
	 * @param driver
	 * @param Index
	 */
	public void switchToAnotherTabWhenTwoTabs(WebDriver driver, int Index) {
		String pid = driver.getWindowHandle();
		Set<String> allIds = driver.getWindowHandles();
		for(String id:allIds) {
			if(!id.equals(pid)) {
				driver.switchTo().window(id);
			}
		}
	}
	
	
	/////////////Screenshot//////////////
	
	/**
	 * This is a generic method to get webpage screenshot
	 * @param driver
	 * @param fileName
	 * @return
	 * @throws IOException
	 */
	public String takeWebpageScreenshot(WebDriver driver, String fileName) throws IOException {
		TakesScreenshot ts=(TakesScreenshot)driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File(".\\Screenshots\\"+fileName+".png");
		Files.copy(src, dest);
		return dest.getAbsolutePath();		//Used for listeners
	}
}
