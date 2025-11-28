package genericUtility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
/**
 * This is an Utility Class which works with Properties file
 * @author Abi
 * @version 25-10-26
 */
public class PropertiesUtility {
	/**
	 * This is generic method to fetch the data from Properties file	`
	 * @param key
	 * @return
	 * @throws IOException
	 */
public String getDataFromProperties(String key) throws IOException {
	FileInputStream fis=new FileInputStream(IPathUtility.propertiesPath);
	Properties prop=new Properties();
	prop.load(fis);
	String value=prop.getProperty(key);
	return value;
	
}
}
