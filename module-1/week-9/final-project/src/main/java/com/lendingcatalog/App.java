package com.lendingcatalog;

import java.io.File;
import java.io.FileNotFoundException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;

public class App {
    private static final String FIELD_DELIMITER = "\\|";
    private static final String FILE_BASE_PATH = "src/main/resources/";
    private List<Members> member = new ArrayList<>();
    private Map<Members, List<Item>> catalog = new HashMap<>();

    public static void main(String[] args) {
        App app = new App();
        app.loadData();
        app.run();

    }

    private void loadData() {
        File membersItemsPath = new File(FILE_BASE_PATH + "members.dat");
        try {
            Scanner memberData = new Scanner(membersItemsPath);
            while (memberData.hasNextLine()) {
                String lineOfText = memberData.nextLine();
                String[] separateMembers = lineOfText.split("\\|");
                String firstName = separateMembers[0];
                String lastName = separateMembers[1];
                String fileName = separateMembers[2];
                Members memberInfo = new Members(firstName, lastName, fileName);
                member.add(memberInfo);
                List<Item> items = loadMemberItems(fileName);
                catalog.put(memberInfo, items);
            }
        } catch (FileNotFoundException e) {
            System.out.println("Sorry, file could not be found " + e.getMessage());
        }
    }
        public List<Item> loadMemberItems(String fileName){
            List<Item> listOfItems = new ArrayList<>();
            File eachMembersItems = new File(FILE_BASE_PATH + fileName);
            try {
                Scanner memberItemsList = new Scanner(eachMembersItems);
                while (memberItemsList.hasNextLine()) {
                    String lineOfText = memberItemsList.nextLine();
                    String[] separateItems = lineOfText.split("\\|");
                    String type = separateItems[0];
                    if (type.equalsIgnoreCase("book")) {
                        Book book = new Book(separateItems[1], separateItems[2], LocalDate.parse(separateItems[3]));
                        listOfItems.add(book);
                    } else if (type.equalsIgnoreCase("movie")) {
                        Movie movie = new Movie(separateItems[1], separateItems[2], LocalDate.parse(separateItems[3]));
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
    private void run() {
    }
}
