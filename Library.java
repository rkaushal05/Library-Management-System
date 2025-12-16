package LibraryManagementSystem;

import java.util.Scanner;

public class Library {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Database manager = new Database();

        while (true) {
            System.out.println("\n------ | Welcome to the Library Management System | ------");
            System.out.println("1. Add Book");
            System.out.println("2. Add Member");
            System.out.println("3. Borrow Book");
            System.out.println("4. Return Book");
            System.out.println("5. List Books");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter Book ID: ");
                    String id = sc.nextLine();
                    System.out.print("Enter Book Title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();
                    manager.addBook(new Books(id, title, author, true));
                    break;

                case 2:
                    System.out.print("Enter Member ID: ");
                    String memberId = sc.nextLine();
                    System.out.print("Enter Member Name: ");
                    String memberName = sc.nextLine();
                    manager.addUser(new Users(memberId, memberName));
                    break;

                case 3:
                    System.out.print("Enter Book ID to borrow: ");
                    String borrowId = sc.nextLine();
                    System.out.print("Enter Member ID: ");
                    String borrowMember = sc.nextLine();
                    manager.borrowBook(borrowId, borrowMember);
                    break;

                case 4:
                    System.out.print("Enter Book ID to return: ");
                    String returnId = sc.nextLine();
                    manager.returnBook(returnId);
                    break;

                case 5:
                    manager.listBooks();
                    break;

                case 6:
                    System.out.println("Exiting Library System... Goodbye!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
