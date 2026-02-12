package Constructor;

public class PersonDefault {
	String name;
	int age;
	
	PersonDefault(){
		name="Carol";
		age=25;
		
	}
	public void greet() {
		System.out.println("Name of the person is: "+name);
		System.out.println("Age of the person is: "+age);
	}

	public static void main(String[] args) {

		PersonDefault p = new PersonDefault();
		p.greet();
	}

}
