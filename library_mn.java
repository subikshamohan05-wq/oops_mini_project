import java.util.Scanner;

class Library {
    String bookName;
    boolean available;

    Library(String bookName) {
        this.bookName = bookName;
        this.available = true;
    }

    void checkAvailability() {
        if (available) {
            System.out.println(bookName + " is available.");
        } else {
            System.out.println(bookName + " is already issued.");
        }
    }

    void issueBook() {
        if (available) {
            available = false;
            System.out.println(bookName + " has been issued.");
        } else {
            System.out.println(bookName + " is not available.");
        }
    }

    void returnBook() {
        if (!available) {
            available = true;
            System.out.println(bookName + " has been returned.");
        } else {
            System.out.println(bookName + " was not issued.");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Library book = new Library("Java Programming");

        int choice;

        do {
            System.out.println("1. Check Availability");
            System.out.println("2. Issue Book");
            System.out.println("3. Return Book");
            System.out.println("4. Exit");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    book.checkAvailability();
                    break;

                case 2:
                    book.issueBook();
                    break;

                case 3:
                    book.returnBook();
                    break;

                case 4:
                    System.out.println("Thank you");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 4);

        sc.close();
    }
}