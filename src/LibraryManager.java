
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class LibraryManager {

    public static void main(String[] args) {

        // book title -> availability
        HashMap<String, Boolean> books = new HashMap<>();
        // user -> list of borrowed books
        HashMap<String, ArrayList<String>> userLoans = new HashMap<>();
        // book title -> user who borrowed it (or null / absent)
        HashMap<String, String> bookToUser = new HashMap<>();

        Scanner input = new Scanner(System.in);

        while (true) {
            System.out.println("-- LIBRARY MENU --");
            System.out.println("1. Add book");
            System.out.println("2. Show books");
            System.out.println("3. Lend book to user");
            System.out.println("4. Return book");
            System.out.println("5. Remove book");
            System.out.println("6. Register user");
            System.out.println("7. Show books of a user");
            System.out.println("8. Exit");

            int choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("Enter book title:");
                    String title = input.nextLine();

                    if (books.containsKey(title)) {
                        System.out.println("The book is already in the library.");
                    } else {
                        books.put(title, true);
                        System.out.println("The book has been added.");
                    }
                    break;

                case 2:
                    if (books.isEmpty()) {
                        System.err.println("Book list is empty!");
                    } else {
                        System.out.println("Book list:");
                        for (String t : books.keySet()) {
                            boolean available = books.get(t);
                            String status = available ? "Available" : "Borrowed";
                            System.out.println(" - " + t + ": " + status);
                        }
                    }
                    break;

                case 3:
                    while (true) {
                        System.out.println("Enter user name:");
                        String user = input.nextLine();

                        if (!userLoans.containsKey(user)) {
                            System.out.println("User not found in the registry.\nPlease register the user first.");
                            break;
                        }

                        System.out.println("Enter book title:");
                        String loanTitle = input.nextLine();

                        if (!books.containsKey(loanTitle)) {
                            System.out.println("Book NOT found in the library.");
                            System.out.println("Do you want to enter another title? (yes/no)");
                            String r = input.nextLine();
                            if (r.equalsIgnoreCase("yes")) {
                                continue;
                            } else {
                                break;
                            }
                        }

                        boolean available = books.get(loanTitle);

                        if (!available) {
                            System.out.println("Book already borrowed by: " + bookToUser.get(loanTitle));
                            System.out.println("Do you want to choose another book? (yes/no)");
                            String r = input.nextLine();
                            if (r.equalsIgnoreCase("yes")) {
                                continue;
                            } else {
                                break;
                            }
                        }

                        System.out.println("The book is available. Do you want to lend it to " + user + "? (yes/no)");
                        String answer = input.nextLine();

                        if (answer.equalsIgnoreCase("yes")) {
                            books.put(loanTitle, false);
                            bookToUser.put(loanTitle, user);
                            userLoans.get(user).add(loanTitle);

                            System.out.println("Book successfully lent!");
                        } else {
                            System.out.println("Operation cancelled.");
                        }

                        System.out.println("Do you want to manage another loan? (yes/no)");
                        String anotherLoan = input.nextLine();
                        if (anotherLoan.equalsIgnoreCase("yes")) {
                            continue;
                        } else {
                            break;
                        }
                    }
                    break;

                case 4:
                    while (true) {
                        System.out.println("Enter book title:");
                        String returnTitle = input.nextLine();

                        if (!books.containsKey(returnTitle)) {
                            System.out.println("This book does not exist in the system.");
                            break;
                        }

                        boolean available = books.get(returnTitle);
                        if (available) {
                            System.out.println("The book is already available (not currently borrowed).");
                            break;
                        }

                        String user = bookToUser.get(returnTitle);
                        if (user != null) {
                            ArrayList<String> userBookList = userLoans.get(user);
                            if (userBookList != null) {
                                userBookList.remove(returnTitle);
                            }
                        }

                        books.put(returnTitle, true);
                        bookToUser.remove(returnTitle);

                        System.out.println("Book successfully returned by: " + user);

                        System.out.println("Do you want to return another book? (yes/no)");
                        String another = input.nextLine();
                        if (another.equalsIgnoreCase("yes")) {
                            continue;
                        } else {
                            break;
                        }
                    }
                    break;

                case 5:
                    while (true) {
                        System.out.println("Enter title to remove:");
                        String removeTitle = input.nextLine();

                        if (!books.containsKey(removeTitle)) {
                            System.err.println("Book not found in the library.");
                            break;
                        }

                        boolean available = books.get(removeTitle);
                        if (!available) {
                            String user = bookToUser.get(removeTitle);
                            System.err.println("Warning: the book is currently borrowed by " + user + "!");
                            System.out.println("Do you still want to remove it? (yes/no)");
                            String confirmLoan = input.nextLine();

                            if (!confirmLoan.equalsIgnoreCase("yes")) {
                                System.out.println("Operation cancelled.");
                                break;
                            }

                            ArrayList<String> userBookList = userLoans.get(user);
                            if (userBookList != null) {
                                userBookList.remove(removeTitle);
                            }
                            bookToUser.remove(removeTitle);
                        }

                        System.out.println("Are you sure you want to remove \"" + removeTitle + "\" from the library? (yes/no)");
                        String confirm = input.nextLine();

                        if (confirm.equalsIgnoreCase("yes")) {
                            books.remove(removeTitle);
                            System.out.println("Book removed from the library.");
                        } else {
                            System.out.println("Operation cancelled.");
                        }

                        System.out.println("Do you want to remove another book? (yes/no)");
                        String another = input.nextLine();

                        if (another.equalsIgnoreCase("yes")) {
                            continue;
                        } else {
                            break;
                        }
                    }
                    break;

                case 6:
                    System.out.println("Enter user name:");
                    String newUser = input.nextLine();
                    if (userLoans.containsKey(newUser)) {
                        System.out.println("User already registered.");
                    } else {
                        userLoans.put(newUser, new ArrayList<>());
                        System.out.println("User registered.");
                    }
                    break;

                case 7:
                    System.out.println("Enter user name:");
                    String u = input.nextLine();

                    if (!userLoans.containsKey(u)) {
                        System.out.println("User not registered.");
                        break;
                    }

                    ArrayList<String> userBooks = userLoans.get(u);
                    if (userBooks.isEmpty()) {
                        System.out.println("The user has no borrowed books.");
                    } else {
                        System.out.println("Borrowed books for " + u + ":");
                        for (String b : userBooks) {
                            System.out.println("- " + b);
                        }
                    }
                    break;

                case 8:
                    System.out.println("Program terminated.");
                    input.close();
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }

    }
}
