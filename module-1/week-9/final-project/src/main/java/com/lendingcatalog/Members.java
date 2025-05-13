package com.lendingcatalog;

public class Members {
    private String firstName = "";
    private String lastName = "";
    private String fileName = "";

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getFileName() {
        return fileName;
    }

    public Members(String firstName, String lastName, String fileName) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.fileName = fileName;
    }
    @Override
    public String toString() {
        return firstName + " " + lastName + System.lineSeparator();
    }
}
