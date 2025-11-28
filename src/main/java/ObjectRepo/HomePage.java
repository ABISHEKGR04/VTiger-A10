package ObjectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

import genericUtility.SeleniumUtility;

/**
 * This is a Home Page POM Class
 * @author Abi
 * @version 25-11-05
 */
public class HomePage {
	@FindBy(xpath = "//td[@class='tabUnSelected']/a[text()='Leads']")
	private WebElement leadMenu;
	
	@FindBy(xpath = "//td[@class='tabUnSelected']/a[text()='Organizations']")
	private WebElement organizationsMenu;
	
	@FindBy(xpath = "//img[@src='themes/softed/images/user.PNG']")
	private WebElement accountsIcon;
	
	@FindBy(how=How.XPATH,using="//a[text()='Sign Out']")
	private WebElement signoutOptions;
	
	public HomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getLeadMenu() {
		return leadMenu;
	}

	public WebElement getOrganizationsMenu() {
		return organizationsMenu;
	}

	public WebElement getAccountsIcon() {
		return accountsIcon;
	}

	public WebElement getSignoutOptions() {
		return signoutOptions;
	}
	
	/**
	 * This is a business library to click on Leads menu
	 */
	public void clickOnLeadsMenu() {
		getLeadMenu().click();
	}
	/**
	 * This is a business library to click on Organizations menu
	 */
	public void clickOnOrganizationsMenu() {
		getOrganizationsMenu().click();
	}
	/**
	 * This is a business library to perform sign out operation
	 * @param driver
	 */
	public void signOutOperation(WebDriver driver) {
		SeleniumUtility sUtil=new SeleniumUtility();
		sUtil.mouseHovering(driver, getAccountsIcon());
		getSignoutOptions().click();
	}
	
	
}
