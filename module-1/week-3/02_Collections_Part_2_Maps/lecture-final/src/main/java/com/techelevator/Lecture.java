package com.techelevator;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Lecture {

	public static void main(String[] args) {

		System.out.println("####################");
		System.out.println("        MAPS");
		System.out.println("####################");
		System.out.println();

		// Order is not guaranteed
		// Are made up of key-value pairs, each with their own datatype
		// Keys are unique
		// Values can be duplicated
		// Are faster for searching via a technique called hashing

		/*
			"Dan" --> hash algorithm --> 5
			"Bobby" --> hash algorithm --> 5

			[ , , , , , "Dan" --> "Bobby"]
		 */

		Map<String, Integer> namesToZipCodes = new HashMap<>();

		namesToZipCodes.put("Chrysten", 90102);
		namesToZipCodes.put("Dan", 15202);
		namesToZipCodes.put("Bob", 15212);
		namesToZipCodes.put("Dan", 15201); // overwrite Dan -> 15202 with Dan -> 15201

		int dansZipCode = namesToZipCodes.get("Dan");

		if (namesToZipCodes.containsKey("Dan")) {
			System.out.println("Dan is in the map");
		}

		for (String name : namesToZipCodes.keySet()) {
			int zipCode = namesToZipCodes.get(name);

			System.out.println(name + " -> " + zipCode);
		}

		for (Map.Entry<String, Integer> entry : namesToZipCodes.entrySet()) {
			String name = entry.getKey();
			int zipCode = entry.getValue();

			System.out.println(name + " -> " + zipCode);
		}

		namesToZipCodes.remove("Dan"); // remove key-value pair associated with Dan


		System.out.println("####################");
		System.out.println("        SETS");
		System.out.println("####################");
		System.out.println();

		// Order is not guaranteed
		// Values are unique
		// Are faster for searching via a technique called hashing

		Set<String> names = new HashSet<>();

		names.add("Kristin");
		names.add("Bob");
		names.add("Dan");
		names.add("Kristin");

		names.remove("Dan");

		if (names.contains("Dan")) {
			System.out.println("Names Set contains Dan");
		} else {
			System.out.println("Names Set does not contain Dan");
		}

		for (String currName : names) {
			System.out.println("Name: " + currName);
		}

	}

	public boolean hasDuplicate(int[] numbers) {
		Set<Integer> set = new HashSet<>();

		for(int num : numbers) {
			if (!set.add(num)) {
				return true;
			}
		}

		return false;
	}

}
