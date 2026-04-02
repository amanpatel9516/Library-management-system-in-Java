import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Library library = new Library();
        Scanner sc = new Scanner(System.in);

        library.addBook(new Book(1, "Java Programming", "James Gosling"));
        library.addBook(new Book(2, "Data Structures", "Mark Allen Weiss"));
        library.addBook(new Book(3, "Clean Code", "Robert Martin"));
        library.addBook(new Book(4, "Operating Systems", "Silberschatz"));
        library.addBook(new Book(5, "Computer Networks", "Tanenbaum"));

        Member member1 = new Member(101, "Rahul");
        StudentMember student1 = new StudentMember(102, "Priya", "B.Tech CSE", 3);

        System.out.println("Library Management System");
        System.out.println("Submitted to: Suman Sir");
        System.out.println("--------------------------");

        int choice;

        do {
            System.out.println("\nMenu:");
            System.out.println("1. Show all books");
            System.out.println("2. Add book");
            System.out.println("3. Issue book");
            System.out.println("4. Return book");
            System.out.println("5. Search by title");
            System.out.println("6. Search by author");
            System.out.println("7. Member details");
            System.out.println("8. Calculate fine");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    library.displayAllBooks();
                    break;

                case 2:
                    System.out.print("Enter book ID: ");
                    int newId = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter title: ");
                    String newTitle = sc.nextLine();
                    System.out.print("Enter author: ");
                    String newAuthor = sc.nextLine();
                    library.addBook(new Book(newId, newTitle, newAuthor));
                    break;

                case 3:
                    System.out.print("Enter book ID to issue: ");
                    int issueId = sc.nextInt();
                    sc.nextLine();
                    System.out.println("1. Rahul  2. Priya");
                    System.out.print("Choice: ");
                    int issueTo = sc.nextInt();
                    sc.nextLine();
                    if (issueTo == 1)
                        library.issueBook(issueId, member1);
                    else
                        library.issueBook(issueId, student1);
                    break;

                case 4:
                    System.out.print("Enter book ID to return: ");
                    int returnId = sc.nextInt();
                    sc.nextLine();
                    System.out.println("1. Rahul  2. Priya");
                    System.out.print("Choice: ");
                    int returnFrom = sc.nextInt();
                    sc.nextLine();
                    if (returnFrom == 1)
                        library.returnBook(returnId, member1);
                    else
                        library.returnBook(returnId, student1);
                    break;

                case 5:
                    System.out.print("Enter title: ");
                    String searchTitle = sc.nextLine();
                    library.searchBook(searchTitle);
                    break;

                case 6:
                    System.out.print("Enter author name: ");
                    String searchAuthor = sc.nextLine();
                    library.searchBook(searchAuthor, "author");
                    break;

                case 7:
                    member1.displayInfo();
                    student1.displayInfo();
                    break;

                case 8:
                    System.out.print("Days late: ");
                    int days = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Fine (normal): " + student1.calculateFine(days));
                    System.out.println("Fine (rare book): " + student1.calculateFine(days, true));
                    break;

                case 0:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Wrong choice.");
            }

        } while (choice != 0);

        sc.close();
    }
}
