package com.websecuritylab.tool.cli;


import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Properties;

import org.apache.commons.cli.CommandLine;

//
// This is the Process is Run using the parameters gathered from Main.java
//

public class MyProcess {
	
	public int run ( CommandLine commandLine, Properties settings, boolean isVerbose ) {		// VERBOSE is a setting, but it come in as a true/false string
		
		System.out.println("Running with CommandLine: " + commandLine);
		System.out.println("Running with Settings: " + settings.toString());
		System.out.println("Running with Verbose: " + isVerbose);
		
		writeOutput(settings, isVerbose);   			
	
		return 0;
	}
	
	private void writeOutput(Properties settings, boolean isVerbose) {
		String outPath = settings.getProperty("DIR_OUT") + settings.getProperty("NAME_OUT");
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(outPath))) {
            bw.write("This is the HelloCli Output\n");
            bw.write("Sample Output from Settings\n");
            bw.write(settings.getProperty("SAMPLE_TEXT")+"\n");
            bw.write("\n");
            if (isVerbose) {
	            bw.write("Here is some output that is only included with the Verbose option\n");
	            bw.write("\n");
            }
        } catch (IOException e) {
             e.printStackTrace();
        }
	}

}
