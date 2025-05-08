package com.lendingcatalog;

import java.io.File;
import java.io.FileNotFoundException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;

public class App {
    Scanner userInput = new Scanner(System.in);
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
                String[] separateMembers = lineOfText.split(FIELD_DELIMITER);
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
        //System.out.println("Hello, welcome to the catalog!");
    }
        public List<Item> loadMemberItems(String fileName){
            List<Item> listOfItems = new ArrayList<>();
            File eachMembersItems = new File(FILE_BASE_PATH + fileName);
            try {
                Scanner memberItemsList = new Scanner(eachMembersItems);
                while (memberItemsList.hasNextLine()) {
                    String lineOfText = memberItemsList.nextLine();
                    String[] separateItems = lineOfText.split(FIELD_DELIMITER);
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
        System.out.println("Hello, welcome to the catalog!");
        System.out.println("------------------------------");
        printMainMenuSelections();
        int mainMenuSelection = promptForMenuSelection("Please enter your option: ");
        if (mainMenuSelection == 1) {
            displayFullCatalog();
        }else if (mainMenuSelection == 2) {
            System.out.println("------------------------------");
            printFilterSelections();
            int filterMenuSelection = promptForMenuSelection("Please enter your option: ");
            if (filterMenuSelection == 1) {

            }else if (filterMenuSelection == 2) {

            }else if (filterMenuSelection == 3) {

            }else if (filterMenuSelection == 4) {

            } else if (filterMenuSelection == 0) {
                run();
            }

        }else if (mainMenuSelection == 0) {
            System.out.println("Thank you for using the catalog app. We hope you return soon!");
        }


    }
    private void printMainMenuSelections() {
        System.out.println("1: Display full catalog");
        System.out.println("2: Search by filter");
        System.out.println("0: Exit");
        System.out.println();
    }
    private void printFilterSelections() {
        System.out.println("1: Search by catalog user's name");
        System.out.println("2: Search by item name (e.g. book title, movie title, or tool type)");
        System.out.println("3: Search by creator (e.g. book author, movie director, or tool manufacturer)");
        System.out.println("4: Search by year (e.g. book publication date or movie release date)");
        System.out.println("0: Return to main menu");
        System.out.println();
    }
    private int promptForMenuSelection(String prompt) {
        System.out.println(prompt);
        int menuSelection = 0;
        try {
            menuSelection = Integer.parseInt(userInput.nextLine());
        } catch (NumberFormatException e) {
            menuSelection = -1;
        }
        return menuSelection;
    }
    /*private int promptForFilterSelection(String prompt) {
        System.out.println(prompt);
        int filterSelection = 0;
        try {
            filterSelection = Integer.parseInt(userInput.nextLine());
        } catch (NumberFormatException e) {
            filterSelection = -1;
        }
        return filterSelection;
    }*/
    public void displayFullCatalog() {
        for (Map.Entry<Members, List<Item>> fullCatalog : catalog.entrySet()) {
            Members memberName = fullCatalog.getKey();
            List<Item> memberItems = fullCatalog.getValue();
            System.out.println("------------------------------");
            System.out.println();
            System.out.println(memberName);
            for (Item items : memberItems) {
                System.out.println(items);
            }
        }
    }
}
