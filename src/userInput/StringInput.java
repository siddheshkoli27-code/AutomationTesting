package userInput;

import java.util.Scanner;

public class StringInput {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your name");
		String name=sc.next();
		System.out.println("Enter your Course name");
		String course=sc.next();
		System.out.println("Enter your age");
		int age=sc.nextInt();
		System.out.println("My Name is:"+name+" "+"I am pursuing"+course+"course."+" "+"I am"+age+"years old.");
	}

}
