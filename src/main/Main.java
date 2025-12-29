package main;

import dao.BookDAO;
import dao.MemberDAO;
import model.Book;
import model.Member;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BookDAO bookDAO = new BookDAO();
        MemberDAO memberDAO = new MemberDAO();

        while (true) {

            System.out.println("\n===== Library Management System =====");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Add Member");
            System.out.println("4. View Members");
            System.out.println("5. Issue Book");
            System.out.println("6. Return Book");
            System.out.println("7. View Transactions");
            System.out.println("8. Search Book by Title");
            System.out.println("9. Search Transactions by Member");
            System.out.println("10. Exit");
            System.out.print("Enter your choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Please enter a valid number.");
                sc.nextLine();
                continue;
            }
            int choice = sc.nextInt();
            sc.nextLine();
            

            switch (choice) {

                case 1:
                    System.out.print("Enter title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter author: ");
                    String author = sc.nextLine();

                    System.out.print("Enter category: ");
                    String category = sc.nextLine();

                    System.out.print("Enter quantity: ");
                    int quantity = sc.nextInt();

                    if (quantity <= 0) {
                      System.out.println("Quantity must be greater than zero.");
                      break;
                    }


                    bookDAO.addBook(new Book(title, author, category, quantity));
                    break;

                case 2:
                    bookDAO.viewBooks();
                    break;

                case 3:
                    System.out.print("Enter member name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter member email: ");
                    String email = sc.nextLine();

                    memberDAO.addMember(new Member(name, email));
                    break;

                case 4:
                    memberDAO.viewMembers();
                    break;

                case 5:
                    System.out.print("Enter book ID to issue: ");
                    int bookId = sc.nextInt();
                    
                    System.out.print("Enter member ID: ");
                    int memberId = sc.nextInt();
                    
                        
                    if (!memberDAO.memberExists(memberId)) {
                        System.out.println("Invalid member ID.");
                        break;
                    }
                    
                    bookDAO.issueBook(bookId, memberId);
                    break;
                    
                case 6:
                    System.out.print("Enter transaction ID: ");
                    int txnId = sc.nextInt();

                    System.out.print("Enter book ID: ");
                    int returnBookId = sc.nextInt();

                    bookDAO.returnBook(txnId, returnBookId);
                    break;

                case 7:
                    bookDAO.viewTransactions();
                    break;
                    
                case 8:
                    System.out.print("Enter book title keyword: ");
                    String keyword = sc.nextLine();
                    bookDAO.searchBookByTitle(keyword);
                    break;
                    
                case 9:
                    System.out.print("Enter member ID: ");
                    int mid = sc.nextInt();
                    
                    if (!memberDAO.memberExists(mid)) {
                        System.out.println("Invalid member ID.");
                        break;
                    }
                    
                    bookDAO.searchTransactionsByMember(mid);
                    break;
                    
                case 10:
                    System.out.println("Thank you for using Library Management System!");
                    sc.close();
                    System.exit(0);
                    

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
