import java.time.LocalDate;

public class Publication {
    private String title;
    private BookGenre genre;
    private LocalDate publishDate;

    public Publication(String title, BookGenre genre, LocalDate publishDate) {
        this.title = title;
        this.genre = genre;
        this.publishDate = publishDate;
    }

    @Override
    public String toString() {
        return "Publication: " + title +
                ", Genre: " + genre +
                ", Published: " + publishDate;
    }
}