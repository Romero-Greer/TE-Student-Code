package com.techelevator.draw;

import java.awt.*;

public class WoodenPencil {
    // fields
    public static final Color DEFAULT_COLOR = Color.YELLOW;

    private static double stubLength = 0.5;
    private static double maxDullness = 0.3;

    private double length; // in inches
    private final int shape; // 1: round, 2: triangular, 3: hexagonal
    private final Color color;
    private final String hardness; // "B", "HB", "F", "H", "2H"
    private double sharpness; // ranges from 0.0 - 1.0, with 1.0 being the sharpest

    public WoodenPencil(double length, int shape, Color color, String hardness, double sharpness) {
        this.length = length;
        this.shape = shape;
        if (color != null) {
            this.color = color;
        } else {
            this.color = DEFAULT_COLOR;
        }
        this.hardness = hardness;
        this.sharpness = sharpness;
    }


    // getters / setters
    public static double getStubLength() {
        return stubLength;
    }

    public static double getMaxDullness() {
        return maxDullness;
    }

    public static void setStubLength(double stubLength) {
        WoodenPencil.stubLength = stubLength;
    }

    public static void setMaxDullness(double maxDullness) {
        WoodenPencil.maxDullness = maxDullness;
    }


    public double getLength() {
        return length;
    }

    public int getShape() {
        return shape;
    }

    public Color getColor() {
        return color;
    }

    public String getHardness() {
        return hardness;
    }

    public double getSharpness() {
        return sharpness;
    }

    // derived property
    public boolean isSharp() {
        return sharpness > maxDullness;
    }
    public boolean isStub() {
        return length <= stubLength;
    }

    // methods
    public boolean write() {
        double writingWear = 0.25;
        return write(writingWear);
    }

    public boolean write(double writingWear) {
        double newSharpness = sharpness - writingWear;
        if (newSharpness > maxDullness && newSharpness >= 0) {
            sharpness = newSharpness;
            return true; // writing occurred
        }

        return false; // writing did not occur. sharpening is a must.
    }

    public boolean sharpen() {
        double lengthLost = 0.25;
        double newLength = length - lengthLost;

        if (newLength > stubLength && newLength >= 0.0) {
            sharpness = 1.0;
            length = newLength;
            return true; // it was sharpened
        }

        return false; // sharpening was not possible
    }


}
