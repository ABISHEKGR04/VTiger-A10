package ObjectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtility.SeleniumUtility;

/**
 * This is a Creating New Operations page POM class
 * @author Abi
 * @version 25=11=05
 */
public class CreatingNewOrganizationPage {

	@FindBy(xpath = "//input[@name='accountname']")
	private WebElement organizationNameTextField;
	
	@FindBy(xpath = "//input[@name='website']")
	private WebElement websiteTextField;
	
	@FindBy(xpath = "//input[@name='employees']")
	private WebElement employeeTextField;
	
	@FindBy(xpath = "//select[@name='industry']")
	private WebElement industryDropdown;
	
	@FindBy(xpath = "//input[@id='phone']")
	private WebElement phoneTextField;
	
	@FindBy(xpath = "//input[@id='email1']")
	private WebElement emailTextField;
	
	@FindBy(xpath = "//input[@id='ship_city']")
	private WebElement shippingCityTextField;
	
	@FindBy(xpath = "//input[@id='ship_state']")
	private WebElement shippingStateTextField;
	
	@FindBy(xpath = "//input[@id='ship_country']")
	private WebElement shippingCountryTextField;
	
	@FindBy(xpath = "//input[@title='Save [Alt+S]']")
	private WebElement saveButton;
	
	public CreatingNewOrganizationPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	
	public WebElement getOrganizationNameTextField() {
		return organizationNameTextField;
	}
	public WebElement getWebsiteTextField() {
		return websiteTextField;
	}
	public WebElement getEmployeeTextField() {
		return employeeTextField;
	}
	public WebElement getIndustryDropdown() {
		return industryDropdown;
	}
	public WebElement getPhoneTextField() {
		return phoneTextField;
	}
	public WebElement getEmailTextField() {
		return emailTextField;
	}
	public WebElement getShippingCityTextField() {
		return shippingCityTextField;
	}
	public WebElement getShippingStateTextField() {
		return shippingStateTextField;
	}
	public WebElement getShippingCountryTextField() {
		return shippingCountryTextField;
	}
	public WebElement getSaveButton() {
		return saveButton;
	}
	
	/**
	 * This is a business library to create new Organization
	 * @param orgName
	 * @param website
	 * @param emp
	 */
	public void createNewOrganization(String orgName,String website,String emp) {
		getOrganizationNameTextField().sendKeys(orgName);
		getWebsiteTextField().sendKeys(website);
		getEmployeeTextField().sendKeys(emp);
		getSaveButton().click();
	}
	
	/**
	 * This is a business library to create new Organization
	 * @param orgName
	 * @param website
	 * @param industry
	 * @param phone
	 */
	public void createNewOrganization(String orgName,String website,String industry,String phone) {
		getOrganizationNameTextField().sendKeys(orgName);
		getWebsiteTextField().sendKeys(website);
		new SeleniumUtility().selectoptionByValue(getIndustryDropdown(), industry);
		getPhoneTextField().sendKeys(phone);
		getSaveButton().click();
	}
	
	/**
	 * This is a business library to create new Organization
	 * @param orgName
	 * @param website
	 * @param phone
	 * @param email
	 * @param shippingCity
	 * @param shippingState
	 * @param shippingCountry
	 */
	public void createNewOrganization(String orgName,String website,String phone,String email,String shippingCity,String shippingState,String shippingCountry) {
		getOrganizationNameTextField().sendKeys(orgName);
		getWebsiteTextField().sendKeys(website);
		getPhoneTextField().sendKeys(phone);
		getEmailTextField().sendKeys(email);
		getShippingCityTextField().sendKeys(shippingCity);
		getShippingStateTextField().sendKeys(shippingState);
		getShippingCountryTextField().sendKeys(shippingCountry);
		getSaveButton().click();
	}
	
}
