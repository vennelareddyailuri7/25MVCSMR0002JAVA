package labprogram;

class Book{
    int bookId;
    String bookName;
    String author;
    double price;

    //1.default constructor
    Book() {
        bookId = 101;
        bookName = "Unknown";
        author = "Unknown";
        price = 0.0;
    }
    //2.parameter constructor (4 parameters)
    Book(int bookId, String bookName, String author, double price) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.price = 0.0;
    }
    //3.overload constructer (2 parameters)
    Book(int bookId, String bookName) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = "not assigned";
        this.price = 0.0;
    }
    //overloas constructor(3 parameters)
    Book(int bookId, String bookName, String author) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.price = 0.0;
    }

    //display method
    void display(){
        System.out.println("Book ID :" + bookId);
        System.out.println("Book name :" + bookName);
        System.out.println("Auther : " + author);
        System.out.println("Price :" + price);
        System.out.println("--------------------");

    }
}

public class BookDriver {
    public static void main(String[] args) {

        Book b1 = new Book();
        Book b2 = new Book(102,"java programming","james gosling",650.0);
        Book b3 = new Book(105,"python programming","anonmous",600);
        Book b4 = new Book(104,"effective java","joshua bloch",700.0);

        //display all objects
        b1.display();
        b2.display();
        b3.display();
        b4.display();

    }


}
