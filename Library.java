import java.util.ArrayList;
import java.util.HashMap;

public class Library {

    private ArrayList<Book> books;
    private HashMap<Integer, ArrayList<Book>> issuedBooks;

    public Library() {
        books = new ArrayList<>();
        issuedBooks = new HashMap<>();
    }

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added: " + book.getTitle());
    }

    public void displayAllBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in library.");
            return;
        }

        System.out.println("\nAll Books:");
        for (Book b : books) {
            System.out.println(b);
        }
    }

    public void issueBook(int bookId, Member member) {
        for (Book b : books) {
            if (b.getBookId() == bookId) {
                if (!b.isAvailable()) {
                    System.out.println("Book is already issued.");
                    return;
                }

                b.setAvailability(false);
                int memberId = member.getMemberId();

                if (!issuedBooks.containsKey(memberId)) {
                    issuedBooks.put(memberId, new ArrayList<>());
                }

                issuedBooks.get(memberId).add(b);
                System.out.println(b.getTitle() + " issued to " + member.getName());
                return;
            }
        }
        System.out.println("Book not found.");
    }

    public void returnBook(int bookId, Member member) {
        int memberId = member.getMemberId();

        if (!issuedBooks.containsKey(memberId) || issuedBooks.get(memberId).isEmpty()) {
            System.out.println(member.getName() + " has no books to return.");
            return;
        }

        ArrayList<Book> memberBooks = issuedBooks.get(memberId);

        for (Book b : memberBooks) {
            if (b.getBookId() == bookId) {
                b.setAvailability(true);
                memberBooks.remove(b);

                if (memberBooks.isEmpty()) {
                    issuedBooks.remove(memberId);
                }

                System.out.println(b.getTitle() + " returned by " + member.getName());
                return;
            }
        }

        System.out.println("This book was not issued to " + member.getName());
    }

    public void searchBook(String title) {
        System.out.println("Searching by title: " + title);
        boolean found = false;

        for (Book b : books) {
            if (b.getTitle().toLowerCase().contains(title.toLowerCase())) {
                System.out.println(b);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No book found.");
        }
    }

    public void searchBook(String keyword, String searchType) {
        System.out.println("Searching by " + searchType + ": " + keyword);
        boolean found = false;

        for (Book b : books) {
            if (searchType.equalsIgnoreCase("author")
                    && b.getAuthor().toLowerCase().contains(keyword.toLowerCase())) {
                System.out.println(b);
                found = true;
            } else if (searchType.equalsIgnoreCase("title")
                    && b.getTitle().toLowerCase().contains(keyword.toLowerCase())) {
                System.out.println(b);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No book found.");
        }
    }
}
