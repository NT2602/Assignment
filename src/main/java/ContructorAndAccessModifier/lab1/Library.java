package ContructorAndAccessModifier.lab1;

public class Library {
    public void displayBookInfo(Book book){
        System.out.println("--------------------------------");
        System.out.println("Title: " + book.title);
        System.out.println("Author: " + book.author);
        System.out.println("Publication Year: " + book.publicationYear);
    }

    public static void main(String[] args){

        Book book1 = new Book(
                "book1",
                "book1",
                1
        );

        Book book2 = new Book(
                "Book2",
                "Book2",
                2
        );

        Book book3 = new Book(
                "Book3",
                "Book3",
                3
        );
        Library library = new Library();
        // Display information
        library.displayBookInfo(book1);
        library.displayBookInfo(book2);
        library.displayBookInfo(book3);
    }
}
