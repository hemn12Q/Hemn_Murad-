import java.util.Scanner;

//the base structure is here ;

public class LibrarySystem {
    static Scanner input = new Scanner(System.in);

    public static void main(String args[]) {

        System.out.println("please enter the maximum number of books in the library");
        int maxSize = input.nextInt();

        String[] books = new String[maxSize];

        int count = 0;

        input.nextLine();

        // ima get the menu code here:
        int choice = 0;
        do {

            System.out.println("LIBRARY SYSTEM MENUE ");
            System.out.println("1.add new book ");
            System.out.println("2. show books ");
            System.out.println("3.find a book");
            System.out.println("4.total books count");
            System.out.println("5.exit");
            System.out.println("choose: ");
            choice = input.nextInt();

            switch (choice) {

                case 1:
                    // for later ima come back here:::::::::::::!!!! dont forget !!:
                    count = addbook(books, count);
                    break;

                case 2:
                    showBooks(books, count);
                    break;

                case 3:
                    System.out.println("choose search method:");
                    System.out.println("1.Linear Search");
                    System.out.println("2.Binary Search");
                    int searchChoice = input.nextInt();
                    if (searchChoice == 1) {
                        linearSearch(books, count);
                    } else if (searchChoice == 2) {
                        binarySearch(books, count);
                    } else {
                        System.out.println("invalid choice");
                    }
                    break;

                case 4:
                    System.out.println("total books :" + count);
                    break;
                case 5:
                    System.out.println("exited");
                    break;

                default:
                    System.out.println("invalid choice");

            }

        } while (choice != 5);
        // we close the Scanner with thuis line:

        input.close();
    }

    public static void showBooks(String[] bookList, int numberofBooks) {

        if (numberofBooks == 0) {
            System.out.println("no book is avalable in libreary.");
        } else {
            System.out.println("-----LIBRARY BOOKS-----");
            for (int i = 0; i < numberofBooks; i++) {
                System.out.println((i + 1) + "." + bookList[i]);
            }
        }
    }

    public static int addbook(String[] bookList, int currentCount) {
        if (currentCount == bookList.length) {
            System.out.println("Library is full! Cannot add more books.");
            return currentCount;
        }

        input.nextLine(); // clear buffer
        System.out.print("Enter book name: ");
        String newBook = input.nextLine();

        bookList[currentCount] = newBook;
        currentCount++;

        System.out.println("Book \"" + newBook + "\" has been added successfully!");
        return currentCount;
    }

    public static void linearSearch(String[] booklist, int currentCount) {
        if (currentCount == 0) {
            System.out.println("Library is empty!");
            return;
        }
        input.nextLine(); // clear buffer
        System.out.println("enter book name to search:");
        String searchBook = input.nextLine();

        boolean found = false;
        for (int i = 0; i < currentCount; i++) {
            if (booklist[i].equalsIgnoreCase(searchBook)) {
                System.out.println("book found at position " + (i + 1));
                found = true;
                break;

            }
        }
        if (!found) {
            System.out.println("Book not found!");
        }

    }

    public static void binarySearch(String[] booklist, int currentCount) {
        if (currentCount == 0) {
            System.out.println("Library is empty!");
            return;
        }

        // Make a copy of the current books
        String[] sortedBooks = new String[currentCount];
        System.arraycopy(booklist, 0, sortedBooks, 0, currentCount);

        // Sort them alphabetically
        java.util.Arrays.sort(sortedBooks);

        input.nextLine(); // clear buffer
        System.out.print("Enter book name to search: ");
        String target = input.nextLine();

        int low = 0;
        int high = currentCount - 1;
        boolean found = false;

        while (low <= high) {
            int mid = (low + high) / 2;
            int compare = target.compareToIgnoreCase(sortedBooks[mid]);

            if (compare == 0) {
                System.out.println("Book found (in sorted list): " + sortedBooks[mid]);
                found = true;
                break;
            } else if (compare > 0) {
                low = mid + 1; // search right side
            } else {
                high = mid - 1; // search left side
            }
        }

        if (!found) {
            System.out.println("Book not found in the sorted list!");
        }
    }

}
