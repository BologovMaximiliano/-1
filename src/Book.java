import java.util.ArrayList;

public class Book {
    private String title;
    private BookGenre genre;
    private Author author;
    private ArrayList<Publication> publications = new ArrayList<>();

    public Book(String title, BookGenre genre, Author author) {
        this.title = title;
        this.genre = genre;
        this.author = author;
    }

    public void addPublication(Publication publication) {
        publications.add(publication);
    }

    public void printFullInfo() {
        System.out.println("Book: " + title);
        System.out.println("Genre: " + genre);
        System.out.println("Author: " + author);
        System.out.println("Publications:");
        for (Publication p : publications) {
            System.out.println("  - " + p);
        }
    }

    public void printShortInfo() {
        System.out.println("Book: " + title +
                ", Author: " + author.getName() +
                ", Publications count: " + publications.size());
    }
}