package testCaseRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import ObjectRepo.CreatingNewOrganizationPage;
import ObjectRepo.HomePage;
import ObjectRepo.OrganizationsPage;
import genericUtility.BaseClass;

public class TC_005 extends BaseClass{

	@Test(groups = {"Regression"})
	public void ORG_002() throws EncryptedDocumentException, IOException, InterruptedException {
		HomePage hp=new HomePage(driver);
		hp.clickOnOrganizationsMenu();
		OrganizationsPage op=new OrganizationsPage(driver);
		op.clickOnNewOrganizationIcon();
		String orgName=eUtil.getSingleDataFromExcel("Organizations", 4, 1);
		String website=eUtil.getSingleDataFromExcel("Organizations", 4, 2);
		String industry=eUtil.getSingleDataFromExcel("Organizations", 4, 3);
		String phone=eUtil.getSingleDataFromExcel("Organizations", 4, 4);
		int randomNumber = jUtil.generateRandomNumber(1000);
		CreatingNewOrganizationPage cnop=new CreatingNewOrganizationPage(driver);
		cnop.createNewOrganization(orgName+randomNumber, website,industry, phone);
		Thread.sleep(2000);
		
	}
}
