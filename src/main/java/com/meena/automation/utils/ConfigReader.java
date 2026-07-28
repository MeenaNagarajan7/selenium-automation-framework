package com.meena.automation.utils;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
	static Properties properties=new Properties();

	static {
		FileInputStream file;
		try {
			file = new FileInputStream("src/main/resources/config/config.properties");
			properties.load(file);
		} 
			
		catch (IOException e) {
			// TODO Auto-generated catch block
			throw new RuntimeException("Unable to load configuration file", e);
		}
	}

	public static String getProperty(String key) {
		return properties.getProperty(key);
	}
		
	
	

}
