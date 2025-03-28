package com.techelevator;

import java.util.*;

public class Lecture {

	public static void main(String[] args) {
		System.out.println("####################");
		System.out.println("       LISTS");
		System.out.println("####################");

		int[] numbers = new int[5];
		List<Integer> numbersList = new ArrayList<>();

		// Lists have a "size" instead of "length"
		int lengthOfArray = numbers.length;
		int sizeOfList = numbersList.size();


		// Lists are 0-based indexed
//		int firstElementOfArray = numbers[0];
//		int firstElementOfList = numbersList.get(0);


		System.out.println("####################");
		System.out.println("Lists are ordered");
		System.out.println("####################");

		numbersList.add(1);  // [1]
		numbersList.add(5);  // [1, 5]
		numbersList.add(10); // [1, 5, 10]


		System.out.println("####################");
		System.out.println("Lists allow duplicates");
		System.out.println("####################");

		numbersList.add(1); // [1, 5, 10, 1]

		System.out.println("####################");
		System.out.println("Lists allow elements to be inserted in the middle");
		System.out.println("####################");

		int[] numbers2 = { 1, 5, 1 }; // [1, 5, 1]
		int[] numbers3 = new int[4];
		for (int i = 0; i < numbers3.length; i++) {
			if (i == 2) {
				numbers3[2] = 10;
			} else if (i > 2) {
				numbers3[i] = numbers2[i-1];
			} else {
				numbers3[i] = numbers2[i];
			}
		}

		numbersList.add(3, 9); // [1, 5, 10, 9, 1]


		System.out.println("####################");
		System.out.println("Lists allow elements to be removed by index");
		System.out.println("####################");

		numbersList.remove(3); // [1, 5, 10, 1]


		System.out.println("####################");
		System.out.println("Find out if something is already in the List");
		System.out.println("####################");

		boolean doesListHave9 = numbersList.contains(9);

		if (numbersList.contains(9)) {
			System.out.println("numbersList does contain a 9");
		} else {
			System.out.println("numbersList does NOT contain a 9");
		}

		// Likely what .contains() is doing behind the scenes
		//		for (int i = 0; i < numbersList.size(); i++) {
		//			if (numbersList.get(i).equals(9)) {
		//				return true;
		//			}
		//		}
		//		return false;


		System.out.println("####################");
		System.out.println("Find index of item in List");
		System.out.println("####################");

		int indexOf1 = numbersList.indexOf(1); // returns the index of the first occurrence  --> index: 0
		int lastIndexOf1 = numbersList.lastIndexOf(1); // return the index of the last occurrence -> index: 3


		System.out.println("####################");
		System.out.println("Lists can be turned into an array");
		System.out.println("####################");

		List<String> namesList = new ArrayList<>();
		namesList.add("Walt");
		namesList.add("Meredith");
		namesList.add("Amanda");
		namesList.add("Ben");

		String[] namesArray = new String[namesList.size()];
		for (int i = 0; i < namesList.size(); i++) {
			namesArray[i] = namesList.get(i);
		}

		String[] namesArrayAgain = namesList.toArray(new String[0]);

		System.out.println("####################");
		System.out.println("Arrays can be turned into a list");
		System.out.println("####################");

		double[] gpaArray = { 2.0, 2.5, 3.0, 2.8 };
		List<Double> gpaList = new ArrayList<>();
		for (int i = 0; i < gpaArray.length; i++) {
			gpaList.add(gpaArray[i]);
		}

//		List<Double> gpaListAgain = Arrays.asList(gpaArray); // won't work because gpaArray is using double primitive instead of Double
		List<String> namesListAgain = Arrays.asList(namesArray);

		System.out.println("####################");
		System.out.println("Lists can be sorted");
		System.out.println("####################");

		System.out.println("Before sorting");

		for (int i = 0; i < gpaList.size(); i++) {
			System.out.println(gpaList.get(i));
		}
		Collections.sort(gpaList);

		System.out.println("After sorting");
		for (int i = 0; i < gpaList.size(); i++) {
			System.out.println(gpaList.get(i));
		}


		System.out.println("####################");
		System.out.println("Lists can be reversed too");
		System.out.println("####################");

		Collections.reverse(gpaList); // reverse the list in place


		System.out.println("####################");
		System.out.println("       FOREACH");
		System.out.println("####################");
		System.out.println();

		// for (datatype currElem : collection) { }
		for (double currGpa : gpaArray) {
			System.out.println(currGpa);
		}

		for (double currGpa : gpaList) {
			System.out.println(currGpa);
		}

		System.out.println("####################");
		System.out.println("Primitive Wrapper Classes");
		System.out.println("####################");
		System.out.println();

		/*
			Primitive Data Types		Primitive Wrapper Classes
			boolean						Boolean
			char						Character

			byte						Byte
			short						Short
			int							Integer
			long						Long

			float						Float
			double						Double
		 */

		List<Integer> myNumbers = new ArrayList<>();

		int sum = 0;
		for (Integer currNum : myNumbers) {
			if (currNum != null) {
				sum += currNum;
			}
		}


		System.out.println("####################");
		System.out.println("       Stacks");
		System.out.println("####################");
		System.out.println();

		// Are also ordered, but not indexed
		// Are last-in, first-out

		Stack<String> urls = new Stack();
		urls.push("https://google.com"); // add to the top of the stack
		urls.push("https://techelevator.com"); // add to the top of the stack
		urls.push("https://espn.com"); // add to the top of the stack

		String mostRecentUrl = urls.peek(); // returns but does not remove item at the top the stack
//		mostRecentUrl = urls.pop(); // returns and removes item at the top the stack

		while (!urls.isEmpty()) { // same as urls.size() > 0
			mostRecentUrl = urls.pop(); // returns and removes item at the top the stack

			System.out.println("Most recent url: " + mostRecentUrl);
		}

		/*
			google         < bottom

			techelevator   < top of stack
			espn
		 */


		System.out.println("####################");
		System.out.println("       Queues");
		System.out.println("####################");
		System.out.println();

		// Are also ordered, but not indexed
		// Are first-in, first-out

		Queue<String> namesInLineForCoffee = new LinkedList<>();

		namesInLineForCoffee.offer("Walt");
		namesInLineForCoffee.offer("Tom");
		namesInLineForCoffee.offer("Andy");
		namesInLineForCoffee.offer("Ben");

		String whoIsNext = namesInLineForCoffee.peek(); // look at which element is next in line, but don't remove
		String nextUp = namesInLineForCoffee.poll(); // return which element is next in line, and remove it from queue

		while (!namesInLineForCoffee.isEmpty()) {
			nextUp = namesInLineForCoffee.poll(); // return which element is next in line, and remove it from queue

			System.out.println(nextUp + " your coffee is ready");
		}


	}
}
