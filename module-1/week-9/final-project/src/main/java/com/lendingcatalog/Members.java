package com.lendingcatalog;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Member;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.io.FileNotFoundException;

public class Members {
    private static final String FIELD_DELIMITER = "\\|";
    private static final String FILE_BASE_PATH = "src/main/resources/";
    private String firstName = "";
    private String lastName = "";
    private String fileName;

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
// May need to move the file-reading logic out of this class and into another.
    public List<Members> loadMembers() {
        List<Members> memberList = new ArrayList<>();
        File membersItemsPath = new File(FILE_BASE_PATH + "members.dat");
        try {
            Scanner memberData = new Scanner(membersItemsPath);
            while (memberData.hasNextLine()) {
                String lineOfText = memberData.nextLine();
                String[] separateMembers = lineOfText.split("\\|");
                firstName = separateMembers[0];
                lastName = separateMembers[1];
                fileName = separateMembers[2];
                Members member = new Members(firstName, lastName, fileName);
                memberList.add(member);
            }
        } catch (FileNotFoundException e) {
            System.out.println("Sorry, file could not be found " + e.getMessage());
        }
        return memberList;
    }
    public List<Item> loadList() {
        List<Item> listOfItems = new ArrayList<>();
        File eachMembersItems = new File(FILE_BASE_PATH + fileName);
        try {
            Scanner memberItemsList = new Scanner(eachMembersItems);
            while (memberItemsList.hasNextLine()) {
                String lineOfText = memberItemsList.nextLine();
                String[] separateItems = lineOfText.split("\\|");
                String type = separateItems[0];
                if (type.equalsIgnoreCase("book")) {
                    Book book = new Book(separateItems[1], separateItems[2], Integer.parseInt(separateItems[3]));
                    listOfItems.add(book);
                } else if (type.equalsIgnoreCase("movie")) {
                    Movie movie = new Movie(separateItems[1], separateItems[2], Integer.parseInt(separateItems[3]));
                    listOfItems.add(movie);
                } else if (type.equalsIgnoreCase("tool")) {
                    Tool tool = new Tool(separateItems[1], separateItems[2], Integer.parseInt(separateItems[3]));
                    listOfItems.add(tool);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Sorry, file could not be found " + e.getMessage());
        }
        return listOfItems;
    }
}
