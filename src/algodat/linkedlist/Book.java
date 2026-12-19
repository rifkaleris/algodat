package algodat.linkedlist;

/**
 * Sample entity used by the demos to show the lists holding domain objects.
 * Natural ordering: by title (case-insensitive), then by year.
 */
public class Book implements Comparable<Book> {
    private final String title;
    private final String author;
    private final int year;

    public Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getYear() {
        return year;
    }

    @Override
    public int compareTo(Book other) {
        int byTitle = title.compareToIgnoreCase(other.title);
        return byTitle != 0 ? byTitle : Integer.compare(year, other.year);
    }

    @Override
    public String toString() {
        return "\"" + title + "\" by " + author + " (" + year + ")";
    }
}
