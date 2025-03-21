package com.techelevator;

import java.util.Scanner;

public class TempConvert {

	public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Please enter the temperature: ");
        String value = input.nextLine();
        int temperature = Integer.parseInt(value);

        System.out.print ("Is the temperature in (C)elsius, or (F)ahrenheit? ");
        value = input.nextLine();
        String degreesType = value;

        int convertedTemp = 0;
        if (degreesType.equals("F")) {
            convertedTemp = (int)((temperature - 32) / 1.8);
        } else if (degreesType.equals("C")) {
            convertedTemp = (int)(temperature * 1.8 + 32);
        }

        String convertedDegrees = "F";
        if (degreesType.equals("F")) {
            convertedDegrees = "C";
        } else if (degreesType.equals("C")) {
            convertedDegrees = "F";
        }

        System.out.println(temperature + degreesType + " -> " + convertedTemp + convertedDegrees);
	}

}
