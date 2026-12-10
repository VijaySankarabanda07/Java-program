

//1. Create a Book class with instance variables title (String) and price (double). 
//Write a parameterized constructor where the parameter names are identical to the instance variable names, 
//and write a display() method to print the book details.



package programs;

public class Book {
	String author;
	String title;
	double price ;
	
Book(String author,String title,double price){
	this.title=title;
	this.price=price;
	this. author=author;
}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Pawan Kalyan Books ");
		System.out.println("*****************************************");
		Book b1=new Book(" Gayathri Vallabh Pandey","THE REAL YOGI",1000000.0);
		Book b2=new Book("Vikas Gorle" ,"Pawan Kalyan Ane Nenu ",650000.0);
		b1.Bookinfo();
		System.out.println("*****************************************");
		b2.Bookinfo();
		
		

		

	}
void Bookinfo() {
	System.out.println("MY BOOK Title:"+title);
	System.out.println("AuthorName:"+author);
	System.out.println("Price of Book:"+price);
	
	

	
}
}

