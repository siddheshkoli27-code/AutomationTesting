package javaFinalTest;

public class Question2 {

	public static void main(String[] args) {

		int num=13;
		if(num>0) {
			System.out.println("Number is Positive");
			if(num%5==0) {
				System.out.println("Number is divisible by 5");
			}else {
				System.out.println("Number is not divisible by 5");
			}
		}else {
			System.out.println("Number is Negative");
		}
	}

}
