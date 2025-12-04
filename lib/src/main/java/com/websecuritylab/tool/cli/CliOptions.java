package com.websecuritylab.tool.cli;

import org.apache.commons.cli.*;

import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.Arrays;

public final class CliOptions {
    public static final String HELP = "help";
    public static final String PROMPT = "prompt";
    public static final String SAVE = "save";
    public static final String READ = "read";
    public static final String OUTPUT = "output";
    public static final String VERBOSE = "verbose";  

    private static final PrintStream OUT = System.out;
    public static int MAX_NUM_LINES = 100;

    private CliOptions() {
    }

    public static final Options getOptions() {
        final Option helpOption = Option.builder("h")
                .required(false)
                .hasArg(false)
                .longOpt(HELP)
                .desc("Print help.")
                .build();
        final Option promptOption = Option.builder("p")
                .required(false)
                .hasArg(false)
                .longOpt(PROMPT)
                .desc("Interactivly prompt for options.")
                .build();
        final Option saveOption = Option.builder("s")
                .required(false)
                .hasArg(false)
                .longOpt(SAVE)
                .desc("Save prompt choices to settings file. Requires also using -p to prompt for custom settings file location.")
                .build();
        final Option readOption = Option.builder("r")
                .required(false)
                .hasArg(true)
                .longOpt(READ)
                .desc("Read choices from the specified settings file.")
                .build();
        final Option outputOption = Option.builder("o")
                .required(false)
                .hasArg(true)
                .longOpt(OUTPUT)
                .desc("Path to output.yaml file.")
                .build();
        final Option verboseOption = Option.builder("v")
                .required(false)
                .hasArg(false)
                .longOpt(VERBOSE)
                .desc("Use verbose output.")
                .build();
        final Options options = new Options();
        options.addOption(helpOption);
        options.addOption(promptOption);
        options.addOption(saveOption);
        options.addOption(readOption);
        options.addOption(outputOption);
        options.addOption(verboseOption);
        return options;
    }

    public static final void printUsage(final String applicationName) {
        final PrintWriter writer = new PrintWriter(OUT);
        final HelpFormatter usageFormatter = new HelpFormatter();
        usageFormatter.printUsage(writer, 80, applicationName, getOptions());
        writer.flush();
        //writer.close();
    }

    public static final void printHelp(final String applicationName) {
        final HelpFormatter formatter = new HelpFormatter();
        final String syntax = applicationName;
        final String usageHeader = "CLI Tool";
        String usageFooter = "Examples: \n";
        usageFooter += "    java -jar HelloCLI.jar -p\n";
        usageFooter += "    java -jar HelloCLI.jar -d /_dev/test/ -r /_dev/test/ -o out.yaml\n";
        formatter.printHelp(syntax, usageHeader, getOptions(), usageFooter);
    }

    public static final CommandLine generateCommandLine(final String[] commandLineArguments) {
        final CommandLineParser cmdLineParser = new DefaultParser();
        CommandLine commandLine = null;
        try {
            commandLine = cmdLineParser.parse(getOptions(), commandLineArguments);
        } catch (ParseException parseException) {
            OUT.println("ERROR: Unable to parse command-line arguments "
                    + Arrays.toString(commandLineArguments) + " due to: "
                    + parseException);
        }
        return commandLine;
    }
}
