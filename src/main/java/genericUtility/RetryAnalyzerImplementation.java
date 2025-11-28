package genericUtility;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzerImplementation implements IRetryAnalyzer {

	int count=1,maxCount=2;
	@Override
	public boolean retry(ITestResult result) {
		while(count<=maxCount) {
			count++;
			return true;
		}
		return false;
	}
}
