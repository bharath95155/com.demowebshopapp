package genericUtilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertiesFileUtils {

	public String readData(String key) throws IOException {
		//Step 1: convert properties file into java readable file	
		FileInputStream fis=new FileInputStream("./src/test/resources/commondata.properties");
		
		//2.create an Object For Properties Class
		Properties propertyobj =new Properties();
		
		//.3 Load the Properties
		propertyobj.load(fis);
		
		//.4 Read the Data
		String value=propertyobj.getProperty(key);
			
			return value;
		}
	
	
	
}
