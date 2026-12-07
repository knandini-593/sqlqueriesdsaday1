
import java.util.ArrayList;

class Book {
    int id;
    String name;
    boolean issued = false;

    Book(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

class Member {
    String name;

    Member(String name) {
        this.name = name;
    }
}

class Library {
    ArrayList<Book> books = new ArrayList<>();

    void addBook(Book b) {
        books.add(b);
    }

    void borrowBook(int id, Member m) {
        for (Book b : books) {
            if (b.id == id) {
                if (!b.issued) {
                    b.issued = true;
                    System.out.println(m.name + " borrowed " + b.name);
                } else {
                    System.out.println("Book already issued");
                }
                return;
            }
        }
        System.out.println("Book not found");
    }

    void returnBook(int id) {
        for (Book b : books) {
            if (b.id == id && b.issued) {
                b.issued = false;
                System.out.println("Book returned");
                return;
            }
        }
        System.out.println("Book not issued or not found");
    }
}

class Main {
    public static void main(String[] args) {
        Library l = new Library();
        Member m = new Member("Nandini");

        l.addBook(new Book(1, "Java"));
        l.addBook(new Book(2, "Python"));

        l.borrowBook(1, m);
        l.borrowBook(1, m);
        l.returnBook(1);
    }
}
