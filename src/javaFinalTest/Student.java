package javaFinalTest;

public class Student {
	
	String name;
	int rollno;
	int marks;
	
	Student(String n, int r,int m){
		name=n;
		rollno=r;
		marks=m;
	}
	public void displayStudent() {
		System.out.println("Student name is:"+name);
		System.out.println("Student roll no is:"+rollno);
		System.out.println("Student marks is:"+marks);
	}

	public static void main(String[] args) {
		Student s=new Student("Carol", 20, 78);
		s.displayStudent();

}


}
