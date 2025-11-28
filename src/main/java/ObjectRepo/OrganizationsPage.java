package ObjectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * This is a Organization Page in POM class
 */
public class OrganizationsPage {

		@FindBy(xpath = "//img[@title='Create Organization...']")
		private WebElement createNewOrganization;

		public OrganizationsPage(WebDriver driver) {
			PageFactory.initElements(driver, this);
		}
		public WebElement getCreateNewOrganization() {
			return createNewOrganization;
		}
		
		/**
		 * This is a business library to click on create new Organization icon
		 */
		public void clickOnNewOrganizationIcon() {
			getCreateNewOrganization().click();
		}

}
