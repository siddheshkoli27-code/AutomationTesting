package javaFinalTest;

public class PhonePe implements PaymentApp {

	@Override
	public void pay(double amount) {
		System.out.println("Payment is done using PhonePe"+" "+"= "+amount);
	}

}
