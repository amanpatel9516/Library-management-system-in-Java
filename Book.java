public class Book {

    private int bookId;
    private String title;
    private String author;
    private boolean availability;

    public Book(int bookId, String title, String author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.availability = true;
    }

    public int getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isAvailable() {
        return availability;
    }

    public void setAvailability(boolean availability) {
        this.availability = availability;
    }

    @Override
    public String toString() {
        String status = availability ? "Yes" : "No";
        return "ID: " + bookId + " | Title: " + title + " | Author: " + author + " | Available: " + status;
    }
}
