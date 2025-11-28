package practice;

import java.io.IOException;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import genericUtility.PropertiesUtility;

public class FetchingDataFromPropertiesFile {

	public static void main(String[] args) throws IOException {
//		FileInputStream fis=new FileInputStream("D:\\Properties\\TextData.properties");
//		Properties prop=new Properties();
//		prop.load(fis);
//		String Url=prop.getProperty("url");
//		System.out.println(Url);
		PropertiesUtility pUtil=new PropertiesUtility();
		String URL=pUtil.getDataFromProperties("url");
		String UN=pUtil.getDataFromProperties("username");
		System.out.println(URL);
		System.out.println(UN);
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(URL);
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys(UN);
		
	}

}
		