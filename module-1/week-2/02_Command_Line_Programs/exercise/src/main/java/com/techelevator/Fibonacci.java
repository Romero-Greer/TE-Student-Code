package com.techelevator;

import java.util.Scanner;

public class Fibonacci {

	public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Please enter a number: ");
        String value = input.nextLine();
        int number = Integer.parseInt(value);

        int first = 0;
        int current = 1;
        int result = first + current;
        System.out.print(first);
        System.out.print("," + current);
        while (result <= number) {
            System.out.print("," + result);
            first = current;
            current = result;
            result = first + current;
        }


    }

}
