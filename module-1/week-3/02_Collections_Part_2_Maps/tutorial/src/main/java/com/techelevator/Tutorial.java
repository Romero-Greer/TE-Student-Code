package com.techelevator;

import java.io.Console;
import java.util.HashMap;
import java.util.Map;

public class Tutorial {
	

    public static void main(String[] args) {

        // Step One: Declare a Map
        Map<String, String> projects = new HashMap<String, String>();

    	// Step Two: Add items to a Map
        projects.put("Ada", "Inventing computer programming");
        projects.put("Grace", "COBAL");
        projects.put("Margaret", "Apollo guidance computer");
        projects.put("Adele", "Graphical user interfaces");
    	
    	// Step Three: Loop through a Map
        projects.remove("Grace");
        for (Map.Entry<String, String> project : projects.entrySet()) {
            System.out.println("The key " + project.getKey() + " is linked to " + project.getValue() + ".");
        }
    }

}
