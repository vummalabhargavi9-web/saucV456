package saucV456;

import java.io.FileInputStream;
import java.util.Properties;

public class Conf {

		static Properties prop;

	    public static String get(String key) {
	        try {
	            prop = new Properties();
	            FileInputStream fis =
	                    new FileInputStream("src/main/resources/config.properties");
	            prop.load(fis);
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return prop.getProperty(key);
	    }
		
	}



