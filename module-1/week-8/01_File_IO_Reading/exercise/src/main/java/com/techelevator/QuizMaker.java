package com.techelevator;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class QuizMaker {

	// Use this scanner for all user input. Don't create additional Scanners with System.in
	private final Scanner userInput = new Scanner(System.in);


	public static void main(String[] args) {
		QuizMaker quizMaker = new QuizMaker();
		quizMaker.run();
	}

	public void run() {
        /* Your code goes here */
        System.out.println("Enter the fully qualified name of the file to read in for quiz questions: ");
        String filePath = userInput.nextLine();
        File quizPath = new File(filePath);
        String answer = "";
        int answerChoice = 0;

        if (!quizPath.exists()) {
            System.out.println("Sorry, cannot find file: " + filePath);
        } else {
            try (Scanner fileInput = new Scanner(quizPath)) {
                while (fileInput.hasNextLine()) {
                    String lineOfText = fileInput.nextLine();
                    String[] choices = lineOfText.split("\\|");
                    String question = choices[0];

                    System.out.println(question);
                    for (int i = 1; i <= 4; i++) {
                        if (choices[i].contains("*")) {
                            answer = choices[i].substring(0, (choices[i].length() - 1));
                            answerChoice = i;
                            System.out.println(i + ". " + answer);
                        } else {
                            System.out.println(i + ". " + choices[i]);
                        }
                    }
                    System.out.println("Your answer: ");
                    String userAnswer = userInput.nextLine();
                    if (answerChoice == Integer.parseInt(userAnswer)) {
                        System.out.println("RIGHT!");
                    } else {
                        System.out.println("WRONG!");
                    }
                }
            } catch (IOException e) {
                System.out.println("Sorry, error while trying to read file: " + e.getMessage());
            }
        }
    }
}
