package javaFinalTest;

public class Googlepay implements PaymentApp {

	@Override
	public void pay(double amount) {
		System.out.println("Payment is done using Google Pay"+" "+"= "+amount);
		
	}
	

}
