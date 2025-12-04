package com.websecuritylab.tool.cli;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Properties;

import org.apache.commons.cli.CommandLine;
//import org.apache.commons.io.IOUtils;

public class Main {
    private static final String SYNTAX = "java -jar HelloCLI.jar ";
    private static final String FINISH_MSG = "Finished.";
    
	public enum Setting {				// These are the names used to read the PROPERTIES file
		DIR_SETTINGS,
		NAME_SETTINGS,
		DIR_OUT,
		NAME_OUT,		
		VERBOSE, 
		SAMPLE_TEXT
	}
    
    
//	private static final String DIR_OUT = settings.getProperty(Setting.DIR_OUT);
//	private static final String NAME_OUT = settings.getProperty(Setting.NAME_OUT);
//	private static final String DIR_SETTINGS = settings.getProperty(Setting.DIR_SETTINGS);
//	private static final String NAME_SETTINGS = settings.getProperty(Setting.NAME_SETTINGS);
	
//	private static final String SETTINGS_PATH = DIR_SETTINGS + NAME_SETTINGS;
    
    //static boolean isVerbose = false;
    //static Properties settings;
    //static String settingsPath;
    //static String outputPath = "out.yaml";
    
	public static void main(String[] args) {
	    SettingsManager settingsManager = new SettingsManager();
	    Properties settings;
	    String settingsPath;
	    boolean isVerbose = false;

        //System.out.println("Got Property DIR_OUT: " + DIR_OUT);
        String mainCmd = SYNTAX + String.join(" ", Arrays.asList(args));
        System.out.println(mainCmd);
        CommandLine cl = CliOptions.generateCommandLine(args);
        System.out.println("Running...");
        try (BufferedReader buf = new BufferedReader(new InputStreamReader(System.in))) {
        	settingsManager.loadDefaultSettings();						        // load DEFAULT_SETTINGS where the CUSTOM_SETTINGS_PATH s
        	//String SETTINGS_PATH = settings.getProperty(Setting.DIR_SETTINGS) + settings.getProperty(Setting.NAME_SETTINGS);		// Now settings are from the CUSTOM_SETTINGS_PATH in the DEFAULT_SETTINGS properties file. Yes, its a little odd.

        	if (cl.hasOption(CliOptions.HELP)) {
                CliOptions.printHelp(SYNTAX);
                finish();
            } 
            if (cl.hasOption(CliOptions.SAVE) && !cl.hasOption(CliOptions.PROMPT)) {
            	System.out.println("Error: Saving settings requires also using -p to prompt for custom settings file path.");
                finish();
            }
                       
            if (cl.hasOption(CliOptions.READ)) {
            	settingsPath = cl.getOptionValue(CliOptions.READ);
                System.out.println("Running HelloCli from saved settings: " + settingsPath);
            	settingsManager.loadCustomSettings(settingsPath);
 				//MyProcess.run(cl,SettingsManager.getProps());
                //finish();
            }      
                    
            settings = settingsManager.getProps();
        	
            if (cl.hasOption(CliOptions.VERBOSE)) settings.setProperty("VERBOSE", "true");		
            if (settings.getProperty("VERBOSE") == "true") isVerbose = true;						// Verbose is a String in the settions file


            if (cl.hasOption(CliOptions.PROMPT)) {						//TODO: Replace String with enum, but this made the code hard to read
               	settings.setProperty("DIR_OUT", getDirectoryEntry(settings.getProperty("DIR_OUT"), "Enter Directory for output file.", buf));
               	settings.setProperty("NAME_OUT", getTextEntry(settings.getProperty("NAME_OUT"), "Enter Name for output file.", buf));
               	settings.setProperty("SAMPLE_TEXT", getTextEntry(settings.getProperty("SAMPLE_TEXT"), "Enter Sample text for the output file.", buf));
               
                if (cl.hasOption(CliOptions.SAVE)) {
                	settings.setProperty("DIR_SETTINGS", getDirectoryEntry(settings.getProperty("DIR_SETTINGS"), "Enter Directory for saved settings file.", buf));
                	settings.setProperty("NAME_SETTINGS", getTextEntry(settings.getProperty("NAME_SETTINGS"), "Enter Name for saved settings file.", buf));
                	
                	settingsPath = settings.getProperty("DIR_SETTINGS") + settings.getProperty("NAME_SETTINGS");
           	
                	System.out.println("Saving settings to file: " + settingsPath);

                   	settingsManager.saveSettings(settingsManager.getProps(), settingsPath);
                }
            } 
            
            //System.out.println("Running: " + SYNTAX + " -o " + settings.getProperty("DIR_OUT"));
                        
            new MyProcess().run(cl,settingsManager.getProps(), isVerbose);

        } catch (IOException e) {
            e.printStackTrace();
            return;
		} 
	
	}
	
    private static String getSettingsPathEntry(BufferedReader buf) throws IOException {
        System.out.print("Enter Directory for saving the Settings properties. (required)");
        String entry = buf.readLine();
        if (!entry.equals("")) {
            if (!entry.endsWith("/") && !entry.endsWith("\\")) entry = entry + "/";
            if (!fileFolderExists(entry))
                abort("Aborting program.  The output directory (" + entry + ") does not exist.");
        }
        return entry;
    }
    

    private static String getDirectoryEntry(String origValue, String instructions, BufferedReader buf) throws IOException {
        //System.out.print("Enter Directory for output file. Leave blank to create output.yaml in current directory. ");
        System.out.print(instructions + " Leave blank to use current value: " + origValue + ": ");
        String entry = buf.readLine();
        
        if (entry.equals("")) { 
        	entry = origValue; 
        }
        else {
            if (!entry.endsWith("/") && !entry.endsWith("\\")) entry = entry + "/";
            if (!fileFolderExists(entry))
                abort("Aborting program.  The output directory (" + entry + ") does not exist.");
        }

        return entry;
    }
    
    private static String getTextEntry(String origValue, String instructions, BufferedReader buf) throws IOException {
        System.out.print(instructions + " Leave blank to use current value: " + origValue + ": ");
        String entry = buf.readLine();
        
        if (entry.equals("")) { 
        	entry = origValue; 
        }

        return entry;
    }
    
//    private static void saveSettings(Properties props, String path) {
////		if (new File(path).exists())
////			throw new WatermarkRuntimeException("Watermark audit config file (" + path + ") already exists.  Choose another location for the new watermark file.");
//
//    	
//        try (OutputStream outputStream = new FileOutputStream(path)) {
//            props.store(outputStream, "This is the HelloCLI Customer Settings File");
//            System.out.println("Properties written to application.properties successfully.");
//        } catch (IOException e) {
//            System.err.println("Error writing properties to file: " + e.getMessage());
//            e.printStackTrace();
//        }
//        
////    	File file = new File(path);
////    	try {
////            if (file.createNewFile()) {
////                System.out.println("File created successfully: " + file.getName());
////            } else {
////                System.out.println("File already exists: " + file.getName());
////            }
////        } catch (IOException e) {
////            System.err.println("An error occurred while creating the file: " + e.getMessage());
////        }
//        
////		try (BufferedWriter bw = new BufferedWriter(new FileWriter(path))) {
////			for (Setting pName : Setting.values()) {
////				System.out.println("Gonna write: " + pName + " with value: " + PropsManager.getProperty(pName));
////			}
//////			bw.write("watermarks:\n");
//////			bw.write(" - '" + watermark + "'\n");
//////			bw.write("# Remove the comments below to modify include/excluede rules\n");
//////			bw.write("# includePatterns:\n");
//////			bw.write("# - '<YOUR_WATERMARKED_FILE_PATTERNS>'\n");
//////			bw.write("#\n");
//////			bw.write("# excludePatterns:\n");
//////			bw.write("# - '<YOUR_UN-WATERMARKED_FILE_PATTERNS>'\n");
////		} catch (IOException e) {
////			// TODO Auto-generated catch block
////			e.printStackTrace();
////		}
//	}

    private static void abort(String message) {
        System.err.println(message);
        CliOptions.printUsage(SYNTAX);
        CliOptions.printHelp(SYNTAX);
        System.exit(-1);
    }

    
    private static boolean fileFolderExists(String path) {
        File someFile = new File(path);
        return someFile.exists();
    }

   
    private static void finish() {
        System.out.println(FINISH_MSG);
        System.exit(0);
    }

}
