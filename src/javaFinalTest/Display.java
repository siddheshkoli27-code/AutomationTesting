package javaFinalTest;

public class Display {
	
	public void show(int a,double d,String s) {
		System.out.println(a);
		System.out.println(d);
		System.out.println(s);
	}

	public static void main(String[] args) {
		Display d1=new Display();
		d1.show(10, 15.5, "Java");
	}

}
