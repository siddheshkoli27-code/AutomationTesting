package Constructor;

public class BookDefault {
	String title;
	String author;
	int price;
	BookDefault(){
		title="White Flower";
		author="Mike Hesson";
		price=700;
	}
	public void displaydetails() {
		System.out.println("Title name is: " +title);
		System.out.println("Author name is: " +author);
		System.out.println("Price of the Book: " +price);
		
	}

	public static void main(String[] args) {
		BookDefault b= new BookDefault();
		b.displaydetails();
	}

}
