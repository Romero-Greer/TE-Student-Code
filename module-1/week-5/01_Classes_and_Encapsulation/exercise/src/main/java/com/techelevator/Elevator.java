package com.techelevator;

public class Elevator {
    private int currentFloor = 1;
    private int numberOfFloors;
    private boolean isDoorOpen;
    public int getCurrentFloor() {
        return currentFloor;
    }

    public int getNumberOfFloors() {
        return numberOfFloors;
    }

    public boolean isDoorOpen() {
        return isDoorOpen;
    }

    public Elevator (int numberOfLevels) {
        numberOfFloors = numberOfLevels;
    }
    public void openDoor() {
        isDoorOpen = true;
    }
    public void closeDoor() {
        isDoorOpen = false;
    }
    public void goUp(int desiredFloor) {
        if (!isDoorOpen && desiredFloor <= numberOfFloors && desiredFloor > currentFloor) {
            currentFloor = desiredFloor;
        }
    }
    public void goDown(int desiredFloor) {
        if (!isDoorOpen && desiredFloor < currentFloor && desiredFloor >= 1) {
            currentFloor = desiredFloor;
        }
    }
}
