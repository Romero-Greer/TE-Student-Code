package com.techelevator;

import java.util.Scanner;
import java.io.File;
import java.io.IOException;

public class FileSplitter {

	// Use this scanner for all user input. Don't create additional Scanners with System.in
	private final Scanner userInput = new Scanner(System.in);

	public static void main(String[] args) {
		FileSplitter fileSplitter = new FileSplitter();
		fileSplitter.run();
	}

	public void run() {
		/* Your code goes here */
    File inputFile = null;

    String inputPath = promptForFilePathRead();
    while(!isFileValid(inputPath)) {
        inputPath = promptForFilePathRead();
    }
    inputFile = new File(inputPath);

        System.out.println("---------------------");

        try {
            splitFileOrder(inputFile);
        } catch (IOException e) {
            System.out.println("An error occurred while searching text: " + e.getMessage());
        }
	}
    public void splitFileOrder(File sourceFile) {
        try {
            Scanner dataInput = new Scanner(sourceFile);
            while (dataInput.hasNextLine()) {
                String lineOfText = dataInput.nextLine();
                String[] separate = lineOfText.split("-");

            }
        } catch (IOException e) {
            System.out.println("Sorry, could not find the path: " + sourceFile);
        }
    }


    private boolean isFileValid(String path) {
        if (!path.endsWith(".txt")) {
            System.out.println("File does not have '.txt' extension");
            return false;
        }

        File file = new File(path);
        if (!file.exists()) {
            // make sure path is a full path
            File parent = file.getParentFile();
            if (parent == null) {
                System.out.println("Enter a full path for the file location.");
                return false;
            }

            // directory of file exists (but not the file itself) is considered valid
            if (file.getParentFile().isDirectory() && file.getParentFile().exists()) {
                return true;
            } else {
                System.out.println(path + " does not exist");
                return false;
            }
        }
        if (!file.isFile()) {
            System.out.println(path + " is not a file");
            return false;
        }

        return true;
    }

    // ** methods prompting for user input **

    private String promptForFilePathRead() {
        System.out.println("Where is the input file (please include the path to the file)?");
        return userInput.nextLine();
    }
}
