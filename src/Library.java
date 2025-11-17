import java.util.Arrays;

public class Library {
    String name;
    int year;
    Book[] books;

    public Library(String name, int year, Book[] books) {
        this.name = name;
        this.year = year;
        this.books = books;
    }

    void display() {
        System.out.println("The " + this.year + " " + this.name);
        System.out.println("It has the following books in the library:");
        int i=1;
        for ( Book book: books ) {
            System.out.println(i + ". " + book.display());
            i++;
        }
    }

//    @Override
//    public String toString() {
//        return "This is the '" + name + '\'' +
//                ", created in the year " + year +
//                ", it has the following books" + Arrays.toString(books);
//    }
}
