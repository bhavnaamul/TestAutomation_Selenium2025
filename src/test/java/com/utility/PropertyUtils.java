package com.utility;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

import com.constants.ENV;

public class PropertyUtils {
	
	public static String propertyLoader(ENV env, String propertyName) {
		Properties properties = new Properties();
		BufferedReader fis = null;
		String fileName=System.getProperty("user.dir")+"\\src\\test\\java\\config\\"+env+".properties";
	     try {
	         fis = new BufferedReader(new FileReader(fileName));
	         properties.load(fis);
	      } catch(FileNotFoundException fnfe) {
	         fnfe.printStackTrace();
	         throw new RuntimeException("failed to load the property file---" + fileName);
	      } catch(IOException ioe) {
	         ioe.printStackTrace();
	         throw new RuntimeException("failed to load the property file---" + fileName);
	      } finally {
	         try {
				fis.close();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
	      }
	     
		return properties.getProperty(propertyName);
	}

}
