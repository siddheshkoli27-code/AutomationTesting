package javaFinalTest;

public class Question4 {

	public static void main(String[] args) {

		int i=1;
		int sum=0;
		while(i<=100) {

			if(i%2!=0) {
				sum=sum+i;
				System.out.println("Sum of Number is:"+sum);
			}i++;
		}
	}

}
