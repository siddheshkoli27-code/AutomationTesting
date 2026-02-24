package array;

import java.util.ArrayList;
import java.util.Collections;

public class AssignmentQues2 {

	public static void main(String[] args) {

		//Create Array list
		ArrayList<Integer> numbers = new ArrayList<>();
		numbers.add(89);
		numbers.add(78);
		numbers.add(56);
		numbers.add(45);
		numbers.add(199);	
		System.out.println("Print array list :"+numbers);
		
		//Task 1:How do you retrieve the element at index 4 from an ArrayList in Java?
		System.out.println("Retrieve the element at index 4 from Array List :"+numbers.get(4));
		
		//Task 2:Write a Java program to insert 200 at the third position in an ArrayList of colors
		numbers.add(2, 200);
		System.out.println("Updated Array List after 200 inserted at third position :"+numbers);
		
		//Task 3:How do you remove an element 78 from an ArrayList
		numbers.remove(1);
		System.out.println("Updated Array List after element 78 removed from Array List :"+numbers);
		
		//Task 4: Iterate through an ArrayList using a for each loop
		for(int num :numbers) {
			System.out.println("Iterating through an Array List :"+numbers);
		}
		
		//Task 5:print whole ArrayList
		System.out.println("Whole Array List :"+numbers);
		
		//Task 6:sort an ArrayList in alphabetical order.
		Collections.sort(numbers);
		System.out.println("Array List after sorted in Alphabetical order :"+numbers);
		
		//Task 7:reverse an ArrayList
		Collections.reverse(numbers);
		System.out.println("Reverse Array List :"+numbers);
		
	}

}
