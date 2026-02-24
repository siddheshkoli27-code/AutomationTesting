package array;

import java.util.ArrayList;
import java.util.Collections;

public class AssignmentQues1 {

	public static void main(String[] args) {

		ArrayList<String> colour = new ArrayList<>();

		colour.add("Red");
		colour.add("Blue");
		colour.add("Green");
		colour.add("Yellow");

		System.out.println("Array List after adding elements :" + colour);

		// Task 1:How do you retrieve the element at index 2 from an ArrayList in Java?
		System.out.println("Element at index 2 from Array List :" + colour.get(2));

		// Task 2:Write a Java program to insert "Purple" at the second position in an
		// ArrayList of colors
		colour.add(1, "Purple");
		System.out.println("Element at index 2 from Array List after adding Purple :" + colour);

		// Task 3:How do you remove an element "Green" from an ArrayList
		colour.remove(3);
		System.out.println("Array List after removing Green: " + colour);

		// Task 4:print whole ArrayList
		System.out.println("Printing whole Array List :" + colour);

		// Task 5:sort an ArrayList of colors in alphabetical order.
		Collections.sort(colour);
		System.out.println("Array List after sorting in Alphabetical order :" + colour);

		// Task 6:reverse an ArrayList
		Collections.reverse(colour);
		System.out.println("Reverse Array List :" + colour);

		// Task 7: Iterate through an ArrayList using a for each loop
		System.out.println("Iterating through Array List");
		for (String col : colour) {
			System.out.println(colour);
		}
	}

}
