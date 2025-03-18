package com.techelevator;

import java.util.Scanner;

public class Lecture {

    public static void main(String[] args) {

        // Arrays
        double[] scores = new double[5];  // [0.0,0.0,0,0,0]
        double[] scoresVersion2 = new double[3]; // [0,0,0]
        boolean[] booleanArray = new boolean[2]; // [false, false]
        String[] names = new String[10]; // [null, null, ..., null]

        // initialization
        double[] scoresInitialized = { 5.0, 2.1, 3.6 }; // [5.0, 2.1, 3.6]

        // assignment
        scores[0] = 5.0; // [5.0, 0, 0, 0, 0]
        scores[1] = 2.1; // [5.0, 2.1, 0, 0, 0]
        scores[2] = 3.6; // [5.0, 2.1, 3.6, 0, 0]

        // I can ask for the length of any array
        int scoresArrayLength = scores.length;

        // Arrays can be two-dimensional. Or even more.
        int[][] sudokuBoard = new int[9][9];
        sudokuBoard[0][0] = 1; // first row, first col
        sudokuBoard[0][1] = 2; // first row, second col
        sudokuBoard[0][8] = 9; // first row, last col
        sudokuBoard[1][0] = 2; // second row, first col


        // Loops
        // see problems below

        // Strings
        String myString = "stuff";

        myString.length(); // 5
        String result = myString.toUpperCase(); // result -> "STUFF"   myString -> "stuff"   because Strings are immutable
        myString.contains("ff");
        myString = myString.replace("ff", "xx"); // this is how we can overwrite an existing String


        if (myString.equals("stuxx")) {
            System.out.println("My string equals stuxx");
        } else {
            System.out.println("My string does NOT equal stuxx");
        }

        System.out.println("My string is: " + myString);


        boolean[] xyz = { true, true, false, true }; // [true, true, false, true]
        boolean[] abc = xyz;
        abc[0] = false;
        System.out.println(xyz[0]);


        // Command Line Programs
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the price of the item to discount: ");
        String userInput = scanner.nextLine();
        double price = Double.parseDouble(userInput);

        System.out.print("Enter the discount percentage as an integer: ");
        userInput = scanner.nextLine();
        int discountPct = Integer.parseInt(userInput);

        System.out.println("Your discounted amount is: " + (price * (1 - discountPct/100.0)));
    }

    public int getLastElement(int[] array) {
        return array[array.length - 1];
    }


    /*
        array -> [1, 2, 5]
        i -> 3
        sum -> 8

     */
    public int returnTotal(int[] array) {
        int sum = 0;

        for (int i = 0; i < array.length; i++) {
            sum = sum + array[i];
        }

        return sum;
    }

    public int returnTotalUsingWhile(int[] array) {
        int sum = 0;

        int i = 0;
        while (i < array.length) {
            sum = sum + array[i];
            i++;
        }

        return sum;
    }

    public int returnTotalUsingDoWhile(int[] array) {
        int sum = 0;

        if (array.length > 0) {
            int i = 0;
            do {
                sum = sum + array[i];
                i++;
            } while (i < array.length);
        }

        return sum;
    }

    /*

        numbers -> [1, 6, 5, 3, -4]
                                 ^
        largest -> 6
    */
    public int findMaxValue(int[] numbers) {
        int largest = numbers[0];

        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > largest) {
                largest = numbers[i];
            }
        }

        return largest;
    }


    /*

        numbers -> [ 1, 3, 5, 10, 6 ]
        value -> 4

     */
    public boolean containsValue(int[] numbers, int value) {
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == value) {
                return true;
            }
        }

        return false;
    }

    public int howManyTimes(int[] numbers, int value) {
        int howMany = 0;

        for (int i = numbers.length - 1; i >= 0; i--) { // looping in reverse order for fun
            if (numbers[i] == value) {
                howMany++;
            }
        }

        return howMany;
    }

    /*

        numbers -> [1, 2, 3, 4, 5]
                i         ^
                j            ^

     */
    public boolean hasDuplicate(int[] numbers) {
        for (int i = 0; i < numbers.length; i++) {
            for (int j = i+1; j < numbers.length; j++) {
                if (numbers[i] == numbers[j]) {
                    return true;
                }
            }
        }

        return false;
    }


}
