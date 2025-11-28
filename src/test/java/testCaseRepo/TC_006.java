package testCaseRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import ObjectRepo.CreatingNewOrganizationPage;
import ObjectRepo.HomePage;
import ObjectRepo.OrganizationsPage;
import genericUtility.BaseClass;

public class TC_006 extends BaseClass{
	@Test(groups = {"Smoke"})
	public void ORG_003() throws EncryptedDocumentException, IOException, InterruptedException {
		HomePage hp=new HomePage(driver);
		hp.clickOnOrganizationsMenu();
		OrganizationsPage op=new OrganizationsPage(driver);
		op.clickOnNewOrganizationIcon();
		String orgName=eUtil.getSingleDataFromExcel("Organizations", 7, 1);
		String website=eUtil.getSingleDataFromExcel("Organizations", 7, 2);
		String phone=eUtil.getSingleDataFromExcel("Organizations", 7, 3);
		String email=eUtil.getSingleDataFromExcel("Organizations", 7, 4);
		String shippingCity=eUtil.getSingleDataFromExcel("Organizations", 7, 5);
		String shippingState=eUtil.getSingleDataFromExcel("Organizations", 7, 6);
		String shippingCountry=eUtil.getSingleDataFromExcel("Organizations", 7, 7);
		int randomNumber = jUtil.generateRandomNumber(1000);
		CreatingNewOrganizationPage cnop=new CreatingNewOrganizationPage(driver);
		cnop.createNewOrganization(orgName+randomNumber, website, phone,email,shippingCity,shippingState,shippingCountry);
		Thread.sleep(2000);
	}
}
