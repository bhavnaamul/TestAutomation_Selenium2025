
package com.utility;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import com.constants.ENV;
import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import com.ui.pojos.Config;
import com.ui.pojos.EnvDetails;
import com.ui.pojos.Environment;
import com.ui.pojos.EnvironmentConfig;

public class JSONUtility {
	private static EnvironmentConfig config;
	

	public static String readJSON(ENV env) {
		Gson gson = new Gson();
		File jsonFile = new File(System.getProperty("user.dir") + "\\src\\test\\java\\config\\config.json");
		FileReader reader = null;
		try {
			reader = new FileReader(jsonFile);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		Config config = gson.fromJson(reader, Config.class);
		Environment environment = config.getEnvironment().get("QA");
		return environment.getURL();

//		System.out.println(env.getURL());
//		System.out.println(env.getEmailAddress());
//		System.out.println(env.getPassword());

	}

	public static void loadConfig(String filePath) {
        try (	
          		FileReader reader = new FileReader(filePath)) {
            Gson gson = new Gson();
            config = gson.fromJson(reader, EnvironmentConfig.class);
        } catch (JsonIOException | JsonSyntaxException | IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to load config.json");
        }
    }

	 public static EnvDetails getEnvDetails() {
	        return config.getActiveEnvDetails();
	    }
    
}


