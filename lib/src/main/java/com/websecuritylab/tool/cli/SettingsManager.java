package com.websecuritylab.tool.cli;

import java.io.*;
import java.util.*;

import com.websecuritylab.tool.cli.Main.Setting;

public class SettingsManager {
	//private static final PropsManager _instance = new PropsManager();					// This static class is not instantiated externally
	
	public final String DEFAULT_SETTINGS = "defaultSettings.properties";

	private static HashMap<Setting, String> _props = new HashMap<Setting, String>();
	private static Properties props = new Properties();

	
	//
	// Constructor
	//
	public SettingsManager() { }
	
	public void loadDefaultSettings() throws IOException {
		System.out.println("In SettingsManager loading DEFAULT properties from: " + DEFAULT_SETTINGS);
		//loadDefaultProperties(DEFAULT_SETTINGS);	

		try (InputStream is = this.getClass().getClassLoader().getResourceAsStream(DEFAULT_SETTINGS)) {
			//if (is == null) throw new FileNotFoundException(DEFAULT_SETTINGS);
			loadProperties(is);
		} catch (IOException e) {
            throw e;
		}
	}
	
	public void loadCustomSettings(String propsPath) throws IOException {
		//if (propsPath == null) throw new FileNotFoundException();    // CommandLine will require arg for -R
		System.out.println("In SettingsManager loading CUSTOM properties from: " + propsPath);
        try (InputStream is = new FileInputStream(propsPath)) {
			loadProperties(is);
       } catch (IOException e) {
            throw e;
        }

	}

	private void loadProperties(InputStream is) throws IOException {

		props.load(is);
		
		for (Setting pName : Setting.values()) {
			//System.out.println("Loading property: " + pName );
			String aProp = props.getProperty(pName.toString());
			if (aProp!=null) aProp.trim();									// Remove leading and trailing spaces
			_props.put(pName, aProp);		
			//System.out.println(" with value: " + aProp );
		}
	}

	// Usage: PropsHandler.getInstance().getProperty(PropName.HEADSUP_FOLDER))
	// PropsHandler.getProperty(SSOProperties.PropName.HEADSUP_FOLDER)
	public String getProperty(Setting pName) {
		return _props.get(pName);
	}

	public Properties getProps() {
		return props;
	}
	
	public void saveSettings(Properties props, String path) {
//		if (new File(path).exists())
//			throw new WatermarkRuntimeException("Watermark audit config file (" + path + ") already exists.  Choose another location for the new watermark file.");

    	
        try (OutputStream outputStream = new FileOutputStream(path)) {
            props.store(outputStream, "This is the HelloCLI Customer Settings File");
            System.out.println("Properties written to application.properties successfully.");
        } catch (IOException e) {
            System.err.println("Error writing properties to file: " + e.getMessage());
            e.printStackTrace();
        }
	}
}
