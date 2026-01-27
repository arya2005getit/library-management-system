
public class Book {
	int BookID;
	String BookName;
	int Location;
	int totalCopies;
	String authorName;
	int issuedCopies;
	int availableCopies;
	
	Book (String Name, String author , int id, int totalCopies ){
		this.BookName= Name;
		this.authorName=author;
		this.BookID= id;
		this.totalCopies=totalCopies;
		this.issuedCopies=0;
		this.availableCopies=totalCopies;
		this.Location = 0;
		
	}
	
	void issueBook () {
		if (availableCopies>0) {
			issuedCopies=issuedCopies-1;
			availableCopies= availableCopies -1;
		}
		else {
			System.out.println("No copies left" );
		}
	}
	
	void returnBook() {
		if (issuedCopies ==  0) {
			issuedCopies = issuedCopies + 1;
			availableCopies = availableCopies + 1;
		}
	}
	
	void displayDetails() {
		System.out.println("Book ID: "+ BookID);
		System.out.println("BookName: "+ BookName);
		System.out.println("Author Name: "+ authorName);
		System.out.println("Total Copies: "+ totalCopies);
		System.out.println("Issued Copies"+ issuedCopies);
		System.out.println("Available Copies"+ availableCopies);
	}
}



