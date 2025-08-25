package genericUtility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * This class consist of method related to Property file
 * 
 * @author 91958
 *
 */
public class PropertyFileUtility {
	/**
	 * This method is used to read data from Property File provided key
	 * 
	 * @param key
	 * @return
	 * @throws IOException
	 */
	public String toReadDataFromPropertyFile(String key) throws IOException {

		FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\commonDataVTiger.properties");
		Properties prop = new Properties();
		prop.load(fis);
		String value = prop.getProperty(key);
		return value;

	}
}
