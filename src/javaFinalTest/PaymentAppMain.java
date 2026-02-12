package javaFinalTest;

public class PaymentAppMain {

	public static void main(String[] args) {

		PaymentApp p1;
		p1 = new Googlepay();
		p1.pay(84.34);
		p1 = new PhonePe();
		p1.pay(87.2);
	}

}
