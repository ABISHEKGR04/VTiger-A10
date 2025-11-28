package practice;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import ObjectRepo.LoginPage;
import genericUtility.PropertiesUtility;
import genericUtility.SeleniumUtility;

public class POMPractice {

	public static void main(String[] args) throws IOException {
		WebDriver driver=new FirefoxDriver();
		PropertiesUtility pUtil=new PropertiesUtility();
		SeleniumUtility sUtil=new SeleniumUtility();
		sUtil.implicitWait(driver, 10);
		sUtil.maximizeWindow(driver);
		String url=pUtil.getDataFromProperties("url");
		sUtil.accessApplication(driver, url);
		String un=pUtil.getDataFromProperties("username");
		String pwd=pUtil.getDataFromProperties("password");
//		sUtil.accessApplication(driver, "https://www.facebook.com/");
//		WebElement email=driver.findElement(By.xpath("//input[@id='email']"));
//		email.sendKeys("abi04@gmail.com");
//		driver.navigate().refresh();
//		email.sendKeys("abi04@gmail.com");
		
		LoginPage lp=new LoginPage(driver);
		lp.loginPage(un, pwd);
		
	}

}
