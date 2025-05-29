package com.lendingcatalog;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;

public class App {
    private Scanner userInput = new Scanner(System.in);
    private static final String FIELD_DELIMITER = "\\|";
    private static final String FILE_BASE_PATH = "src/main/resources/";
    //private List<Members> member = new ArrayList<>();
    //private Map<Members, List<Item>> catalog = new HashMap<>();
    private Map<String, List<Item>> catalog = new HashMap<>();
    private File booksLog = new File(FILE_BASE_PATH + "logs/book-2025-05-13.log");
    private File moviesLog = new File(FILE_BASE_PATH + "logs/movie-2025-05-13.log");
    private File toolsLog = new File(FILE_BASE_PATH + "logs/tool-2025-05-13.log");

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
                //Members memberInfo = new Members(firstName, lastName, fileName);
                //member.add(memberInfo);
                List<Item> items = loadMemberItems(fileName);
                String memberName = firstName + " " + lastName;
                catalog.put(memberName, items);
            }
        } catch (FileNotFoundException e) {
            System.out.println("Sorry, file could not be found " + e.getMessage());
        }
    }
    public List<Item> loadMemberItems(String fileName){
        List<Item> listOfItems = new ArrayList<>();
        File eachMembersItems = new File(FILE_BASE_PATH + fileName);
        //File bookList = new File(FILE_BASE_PATH + "bookList.dat");
        try (
            Scanner memberItemsList = new Scanner(eachMembersItems);
            PrintWriter bookListOutput = new PrintWriter(new FileOutputStream(booksLog, true));
            PrintWriter movieListOutput = new PrintWriter(new FileOutputStream(moviesLog, true));
            PrintWriter toolListOutput = new PrintWriter(new FileOutputStream(toolsLog, true))
        ) {
            while (memberItemsList.hasNextLine()) {
                String lineOfText = memberItemsList.nextLine();
                String[] separateItems = lineOfText.split(FIELD_DELIMITER);
                String type = separateItems[0];
                if (type.equalsIgnoreCase("book")) {
                    Book book = new Book(separateItems[1], separateItems[2], separateItems[3]);
                    listOfItems.add(book);
                    bookListOutput.println("Book Created at " + LocalDate.now() + " " + LocalTime.now() + System.lineSeparator());
                    bookListOutput.println(book);
                } else if (type.equalsIgnoreCase("movie")) {
                    Movie movie = new Movie(separateItems[1], separateItems[2], separateItems[3]);
                    listOfItems.add(movie);
                    movieListOutput.println("Movie Created at " + LocalDate.now() + " " + LocalTime.now() + System.lineSeparator());
                    movieListOutput.println(movie);
                } else if (type.equalsIgnoreCase("tool")) {
                    Tool tool = new Tool(separateItems[1], separateItems[2], Integer.parseInt(separateItems[3]));
                    listOfItems.add(tool);
                    toolListOutput.println( "Tool Created at " + LocalDate.now() + " " + LocalTime.now() + System.lineSeparator());
                    toolListOutput.println(tool);
                } /*else {
                    continue;
                }*/
                //Need to add something here for the "When item is not a tool, book, or movie." Not sure what yet.
                //update: Not sure if it's as easy as adding "continue" and skipping over it. but maybe? Remember to test
                //update: Tested by adding "ball|basketball|wilson\1" and it did not show up in full catalog or under users items.
                //pretty sure that's just because there's class, constructor, or anywhere for it to go when it reads it. nothing to do with the "continue".
                //I don't think it needs adjustments.
            }
        } catch (FileNotFoundException e) {
            System.out.println("Sorry, file could not be found. " + e.getMessage());
        }
        return listOfItems;
    }
    private void run() {
        startMenu();
    }
    private void startMenu (){
        boolean done = false;
        System.out.println("------------------------------");
        System.out.println("Hello, welcome to the catalog!");
        while (!done) {
            System.out.println("------------------------------");
            printMainMenuSelections();
            int mainMenuSelection = promptForMenuSelection("Please enter your option: ");
            if (mainMenuSelection == 1) {
                displayFullCatalog();
            } else if (mainMenuSelection == 2) {
                printFilterSelections();
            } else if (mainMenuSelection == 0) {
                done = true;
                System.out.println("Thank you for using the catalog app. We hope you return soon!");
            } else {
                System.out.println();
                System.out.println("Not a valid option. Please choose from the options provided.");
            }
        }
    }
    private void printMainMenuSelections() {
        System.out.println("1: Display full catalog");
        System.out.println("2: Search by filter");
        System.out.println("0: Exit");
        System.out.println();
    }
    private void printFilterSelections() {
        boolean done = false;
        while (!done) {
            System.out.println("------------------------------");
            System.out.println("1: Search by catalog user's name");
            System.out.println("2: Search by item name (e.g. book title, movie title, or tool type)");
            System.out.println("3: Search by creator (e.g. book author, movie director, or tool manufacturer)");
            System.out.println("4: Search by year (e.g. book publication date or movie release date)");
            System.out.println("0: Return to main menu");
            System.out.println();
            int filterMenuSelection = promptForMenuSelection("Please enter your option: ");
            if (filterMenuSelection == 1) {
                String userNameSearch = getPromptInput("Please enter first AND last name of user (e.g. \"John Smith\"): ");
                searchByNameFilter(userNameSearch);

            } else if (filterMenuSelection == 2) {
                String itemSearch = getPromptInput("Please enter the title or type: ");
                searchByItemNameFilter(itemSearch);

            } else if (filterMenuSelection == 3) {
                String creatorSearch = getPromptInput("Please enter the name of the author, director, or manufacturer: ");
                searchByItemCreator(creatorSearch);

            } else if (filterMenuSelection == 4) {
                String yearIn = getPromptInput("Please enter the publication year or release date by year only (e.g. yyyy): ");
               /* if (yearIn.length() == 4){
                    yearIn = yearIn + "-01-01";
                    //This works, but may be confusing if you ask for mm-dd, and results give items with different months and days and just takes the year. Not sure if date is supposed to be "yyyy-mm-dd" or if I can switch to int and just ask for year
                }*/
                //int yearSearch = Integer.parseInt(yearIn);
                searchByYear(yearIn);

            } else if (filterMenuSelection == 0) {
                done = true;
            }
        }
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
    private String getPromptInput(String prompt){
        System.out.println(prompt);
        return userInput.nextLine();
    }
    public void displayFullCatalog() {
        for (Map.Entry<String, List<Item>> fullCatalog : catalog.entrySet()) {
            String memberName = fullCatalog.getKey();
            System.out.println("------------------------------");
            System.out.println();
            System.out.println(memberName + "'s Items: ");
            List<Item> memberItems = fullCatalog.getValue();
            for (Item items : memberItems) {
                System.out.println();
                System.out.println(items);
            }
        }
    }
    public void searchByNameFilter (String userName) {
            if (catalog.containsKey(userName)) {
                System.out.println("------------------------------");
                System.out.println();
                System.out.println(catalog.get(userName));
            } else {
                System.out.println();
                System.out.println("------------------------------");
                System.out.println("--No matching items--");
                System.out.println("Please make sure you are entering the first AND last name correctly (Case-sensitive).");

            }
    }
    public void searchByItemNameFilter (String itemName) {
        boolean firstTime = false;
        boolean hasNoMatchingItems = true;
        for (Map.Entry<String, List<Item>> fullCatalog : catalog.entrySet()) {
            String memberName = fullCatalog.getKey();
            firstTime = true;
            List<Item> memberItems = fullCatalog.getValue();
            for (Item items : memberItems) {
                if (items.getName().toLowerCase().contains(itemName.toLowerCase())) {
                    if (firstTime) {
                        System.out.println("------------------------------");
                        System.out.println();
                        System.out.println(memberName);
                        firstTime = false;
                    }
                    System.out.println();
                    System.out.println(items);
                    hasNoMatchingItems = false;
                }
            }
        }
        if (hasNoMatchingItems) {
            System.out.println();
            System.out.println("------------------------------");
            System.out.println("--No matching items--");
            System.out.println("Please make sure spelling is correct.");
        }
    }
    public void searchByItemCreator (String itemCreator) {
        boolean firstTime = false;
        boolean hasNoMatchingItems = true;
        for (Map.Entry<String, List<Item>> fullCatalog : catalog.entrySet()) {
            String memberName = fullCatalog.getKey();
            firstTime = true;
            List<Item> memberItems = fullCatalog.getValue();
            for (Item items : memberItems) {
                if (items.getCreator().toLowerCase().contains(itemCreator.toLowerCase())) {
                    if (firstTime) {
                        System.out.println("------------------------------");
                        System.out.println();
                        System.out.println(memberName);
                        firstTime = false;
                    }
                    System.out.println();
                    System.out.println(items);
                    hasNoMatchingItems = false;
                }
            }
        }
        if (hasNoMatchingItems) {
            System.out.println();
            System.out.println("------------------------------");
            System.out.println("--No matching items--");
            System.out.println("Please make sure spelling is correct.");
        }
    }
    public void searchByYear(String year) {
        boolean firstTime = false;
        boolean hasNoMatchingItems = true;
        for (Map.Entry<String, List<Item>> fullCatalog : catalog.entrySet()) {
            String memberName = fullCatalog.getKey();
            firstTime = true;
            List<Item> memberItems = fullCatalog.getValue();
            for (Item items : memberItems) {
                if (items.getItemYear() != null && items.getItemYear().contains(year)){
                    if (firstTime) {
                        System.out.println("------------------------------");
                        System.out.println();
                        System.out.println(memberName);
                        firstTime = false;
                    }
                    System.out.println();
                    System.out.println(items);
                    hasNoMatchingItems = false;
                }
            }
        }
        if (hasNoMatchingItems) {
            System.out.println();
            System.out.println("------------------------------");
            System.out.println("--No matching items--");
            System.out.println("Please make sure you are only typing the year and using 4 digits (e.g. 2005).");
        }
    }
}
