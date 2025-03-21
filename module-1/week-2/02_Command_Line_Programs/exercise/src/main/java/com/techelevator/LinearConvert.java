package com.techelevator;

import java.util.Scanner;

public class LinearConvert {
    public static int metersToFeet(int meters) {
        final double METERS_TO_FEET = 3.2808399;
        return (int)(meters * 3.2808399);
    }
    public static int feetToMeters(int feet) {
        final double FEET_TO_METERS = 0.3048;
        return (int)(feet * 0.3048);
    }
	public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Please enter the length: ");
        String value = input.nextLine();
        int length = Integer.parseInt(value);

        System.out.print("Is the measurement in (m)eters, or (f)eet? ");
        value = input.nextLine();
        String lengthType = value;

        int convertedLength = 0;
        if (lengthType.equals("m")) {
            convertedLength = metersToFeet(length);
        } else if (lengthType.equals("f")) {
            convertedLength = feetToMeters(length);
        }

        String convertedLengthType = "m";
        if (lengthType.equals("m")) {
            convertedLengthType = "f";
        } else if (lengthType.equals("f")) {
            convertedLengthType = "m";
        }

        System.out.println(length + lengthType + " is " + convertedLength + convertedLengthType);
    }

}
