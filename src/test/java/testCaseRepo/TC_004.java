package testCaseRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import ObjectRepo.CreatingNewOrganizationPage;
import ObjectRepo.HomePage;
import ObjectRepo.OrganizationsPage;
import genericUtility.BaseClass;

public class TC_004 extends BaseClass{
	@Test(groups = {"Regression","Sanity"})
	public void ORG_001() throws EncryptedDocumentException, IOException, InterruptedException {
		HomePage hp=new HomePage(driver);
		hp.clickOnOrganizationsMenu();
		OrganizationsPage op=new OrganizationsPage(driver);
		op.clickOnNewOrganizationIcon();
		String orgName=eUtil.getSingleDataFromExcel("Organizations", 1, 1);
		String website=eUtil.getSingleDataFromExcel("Organizations", 1, 2);
		String employees=eUtil.getSingleDataFromExcel("Organizations", 1, 3);
		int randomNumber = jUtil.generateRandomNumber(1000);
		CreatingNewOrganizationPage cnop=new CreatingNewOrganizationPage(driver);
		cnop.createNewOrganization(orgName+randomNumber, website, employees);
		Thread.sleep(10000);
	}
}
