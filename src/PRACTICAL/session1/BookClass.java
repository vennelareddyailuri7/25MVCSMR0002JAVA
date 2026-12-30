package PRACTICAL.session1;


class Book {
    int bookId;
    String bookName;
    double price;

    // 1. Default constructor
    Book() {
        bookId = 101;
        bookName = "Java";
        price = 450.0;
    }

    // 2. Parameterized constructor
    Book(int id, String name, double p) {
        bookId = id;
        bookName = name;
        price = p;
    }

    // 3. Overloaded constructor
    Book(int id, String name) {
        bookId = id;
        bookName = name;
        price = 300.0;
    }

    void display() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Book Name: " + bookName);
        System.out.println("Price: " + price);
        System.out.println("----------------");
    }
}

// Driver class
public class BookClass {
    public static void main(String[] args) {

        // Calling default constructor
        Book b1 = new Book();

        // Calling parameterized constructor
        Book b2 = new Book(102, "Python", 550.0);

        // Calling overloaded constructor
        Book b3 = new Book(103, "Pandas");

        b1.display();
        b2.display();
        b3.display();
    }
}

