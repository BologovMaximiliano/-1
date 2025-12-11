import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        // Create an author
        Author author1 = new Author(
                "George",
                "Orwell",
                LocalDate.of(1903, 6, 25)
        );

        // Create a book
        Book book1 = new Book("1984", BookGenre.FICTION, author1);

        // Add publications
        book1.addPublication(new Publication(
                "First Edition",
                BookGenre.FICTION,
                LocalDate.of(1949, 6, 8)
        ));

        book1.addPublication(new Publication(
                "Special Edition",
                BookGenre.FICTION,
                LocalDate.of(1950, 1, 10)
        ));

        // Full info
        System.out.println("=== Full Info ===");
        book1.printFullInfo();

        // Short info
        System.out.println("\n=== Short Info ===");
        book1.printShortInfo();

        // Using setter
        author1.setName("Eric");
        System.out.println("\nNew author name: " + author1.getName());
    }
}