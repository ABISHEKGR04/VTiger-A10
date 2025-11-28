package testCaseRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import ObjectRepo.CreatingNewLeadPage;
import ObjectRepo.HomePage;
import ObjectRepo.LeadsPage;
import genericUtility.BaseClass;

@Listeners(genericUtility.ListenersImplementation.class)
public class TC_001Test extends BaseClass {

	int i=0;
	@Test(retryAnalyzer = genericUtility.RetryAnalyzerImplementation.class,groups = {"Smoke","Sanity"})
	public void LE_001() throws EncryptedDocumentException, IOException {
		HomePage hp=new HomePage(driver);
		hp.clickOnLeadsMenu();
		LeadsPage lep=new LeadsPage(driver);
		lep.clickOnCreateNewLeadIcon();
//		if(i<2) {
//			i++;
//		}
//		Assert.fail();			
		String fName=eUtil.getSingleDataFromExcel("Leads", 1, 1);
		String lName=eUtil.getSingleDataFromExcel("Leads", 1, 2);
		String company=eUtil.getSingleDataFromExcel("Leads", 1, 3);
		CreatingNewLeadPage clep=new CreatingNewLeadPage(driver);
		clep.createNewLead(fName, lName, company);
	}
}
