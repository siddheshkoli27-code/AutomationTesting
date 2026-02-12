package practice;

public class Test2 {

	String Company;
	String model;
	int year;
	
	Test2(String c,String m,int y){
		Company=c;
		model=m;
		year=y;	
}
	public void displayCarInfo() {
		System.out.println("Company name :"+Company);
		System.out.println("Model is:"+model);
		System.out.println("Year is"+year);
	}
	public static void main(String args[]) {
	Test2 t = new Test2("TATA", "CNG", 2023);
	t.displayCarInfo();
	

	}
}

