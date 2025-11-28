package testCaseRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import ObjectRepo.CreatingNewLeadPage;
import ObjectRepo.HomePage;
import ObjectRepo.LeadsPage;
import genericUtility.BaseClass;

public class TC_002 extends BaseClass{

	@Test(groups = {"Regression"})
	public void LE_002() throws EncryptedDocumentException, IOException {
		HomePage hp=new HomePage(driver);
		hp.clickOnLeadsMenu();
		LeadsPage lep=new LeadsPage(driver);
		lep.clickOnCreateNewLeadIcon();
		String lName=eUtil.getSingleDataFromExcel("Leads", 4, 1);
		String company=eUtil.getSingleDataFromExcel("Leads", 4, 2);
		String title=eUtil.getSingleDataFromExcel("Leads", 4, 3);
		String leadSource=eUtil.getSingleDataFromExcel("Leads", 4, 4);
		String mobile=eUtil.getSingleDataFromExcel("Leads", 4, 5);
		CreatingNewLeadPage cnlp=new CreatingNewLeadPage(driver);
		cnlp.createNewLead(lName, company,title,leadSource,mobile);
	}
}
