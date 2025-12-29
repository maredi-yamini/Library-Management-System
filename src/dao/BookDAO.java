package dao;

import db.DBConnection;
import model.Book;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;




public class BookDAO {

    public void addBook(Book book) {

        String sql = "INSERT INTO books (title, author, category, quantity) VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setString(3, book.getCategory());
            ps.setInt(4, book.getQuantity());

            ps.executeUpdate();
            System.out.println("Book added successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewBooks() {
        String sql = "SELECT * FROM books";
    
        try (Connection con = DBConnection.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
    
            System.out.println("\n--- Library Books ---");
            while (rs.next()) {
                System.out.println(
                    rs.getInt("book_id") + " | " +
                    rs.getString("title") + " | " +
                    rs.getString("author") + " | " +
                    rs.getString("category") + " | Qty: " +
                    rs.getInt("quantity")
                );
            }
    
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean bookExists(int bookId) {
        String sql = "SELECT 1 FROM books WHERE book_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, bookId);
            return ps.executeQuery().next();
        } catch (Exception e) {
            return false;
        }
    }
    
    
    public void issueBook(int bookId, int memberId) {

        if (!bookExists(bookId)) {
            System.out.println("Invalid book ID.");
            return;
        }        

        String checkQty = "SELECT quantity FROM books WHERE book_id = ?";
        String updateBook = "UPDATE books SET quantity = quantity - 1 WHERE book_id = ?";
        String insertTxn =
            "INSERT INTO transactions (book_id, member_id, issue_date, status) " +
            "VALUES (?, ?, CURDATE(), 'ISSUED')";
    
        try (Connection con = DBConnection.getConnection()) {
    
            PreparedStatement ps1 = con.prepareStatement(checkQty);
            ps1.setInt(1, bookId);
            ResultSet rs = ps1.executeQuery();

    
            if (rs.next() && rs.getInt("quantity") > 0) {
    
                PreparedStatement ps2 = con.prepareStatement(updateBook);
                ps2.setInt(1, bookId);
                ps2.executeUpdate();
    
                PreparedStatement ps3 = con.prepareStatement(insertTxn);
                ps3.setInt(1, bookId);
                ps3.setInt(2, memberId);
                ps3.executeUpdate();
    
                System.out.println("Book issued successfully!");
    
            } else {
                System.out.println("Book not available!");
            }
    
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public void returnBook(int transactionId, int bookId) {

        String getIssueDate =
            "SELECT issue_date FROM transactions WHERE transaction_id = ? AND status='ISSUED'";
    
        String updateBook =
            "UPDATE books SET quantity = quantity + 1 WHERE book_id = ?";
    
        String updateTxn =
            "UPDATE transactions SET return_date = CURDATE(), status='RETURNED', fine_amount = ? " +
            "WHERE transaction_id = ?";
    
        try (Connection con = DBConnection.getConnection()) {
    
            PreparedStatement ps1 = con.prepareStatement(getIssueDate);
            ps1.setInt(1, transactionId);
            ResultSet rs = ps1.executeQuery();
    
            if (!rs.next()) {
                System.out.println("Invalid transaction ID.");
                return;
            }
    
            java.sql.Date issueDate = rs.getDate("issue_date");
            long diffMillis = System.currentTimeMillis() - issueDate.getTime();
            long daysKept = diffMillis / (1000 * 60 * 60 * 24);
    
            int fine = 0;
            if (daysKept > 7) {
                fine = (int) (daysKept - 7) * 5;
            }
    
            PreparedStatement ps2 = con.prepareStatement(updateBook);
            ps2.setInt(1, bookId);
            ps2.executeUpdate();
    
            PreparedStatement ps3 = con.prepareStatement(updateTxn);
            ps3.setInt(1, fine);
            ps3.setInt(2, transactionId);
            ps3.executeUpdate();
    
            System.out.println("Book returned successfully!");
            System.out.println("Days kept: " + daysKept);
            System.out.println("Fine amount: ₹" + fine);
    
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    

    public void viewTransactions() {

        String sql =
        "SELECT t.transaction_id, b.title, m.name, " +
        "t.issue_date, t.return_date, t.status, t.fine_amount " +
        "FROM transactions t " +
        "JOIN books b ON t.book_id = b.book_id " +
        "JOIN members m ON t.member_id = m.member_id";

    
        try (Connection con = DBConnection.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
    
            System.out.println("\n--- Transaction History ---");
            while (rs.next()) {
                System.out.println(
                    rs.getInt("transaction_id") + " | " +
                    rs.getString("title") + " | " +
                    rs.getString("name") + " | " +
                    rs.getDate("issue_date") + " | " +
                    rs.getDate("return_date") + " | " +
                    rs.getString("status") + " | Fine: ₹" + rs.getInt("fine_amount")
                );
            }
    
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public boolean transactionExists(int transactionId) {
        String sql = "SELECT 1 FROM transactions WHERE transaction_id = ? AND status='ISSUED'";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, transactionId);
            return ps.executeQuery().next();
        } catch (Exception e) {
            return false;
        }
    }
    
    public void searchBookByTitle(String keyword) {

        String sql = "SELECT * FROM books WHERE title LIKE ?";
    
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
    
            ps.setString(1, "%" + keyword + "%");
            ResultSet rs = ps.executeQuery();
    
            System.out.println("\n--- Search Results ---");
            boolean found = false;
    
            while (rs.next()) {
                found = true;
                System.out.println(
                    rs.getInt("book_id") + " | " +
                    rs.getString("title") + " | " +
                    rs.getString("author") + " | " +
                    rs.getString("category") + " | Qty: " +
                    rs.getInt("quantity")
                );
            }
    
            if (!found) {
                System.out.println("No books found with given title.");
            }
    
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public void searchTransactionsByMember(int memberId) {

        String sql =
            "SELECT t.transaction_id, b.title, t.issue_date, t.return_date, t.status " +
            "FROM transactions t " +
            "JOIN books b ON t.book_id = b.book_id " +
            "WHERE t.member_id = ?";
    
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
    
            ps.setInt(1, memberId);
            ResultSet rs = ps.executeQuery();
    
            System.out.println("\n--- Member Transaction History ---");
            boolean found = false;
    
            while (rs.next()) {
                found = true;
                System.out.println(
                    rs.getInt("transaction_id") + " | " +
                    rs.getString("title") + " | " +
                    rs.getDate("issue_date") + " | " +
                    rs.getDate("return_date") + " | " +
                    rs.getString("status")
                );
            }
    
            if (!found) {
                System.out.println("No transactions found for this member.");
            }
    
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public List<Book> getAllBooks() {

        List<Book> list = new ArrayList<>();
        String sql = "SELECT * FROM books";
    
        try (Connection con = DBConnection.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
    
            while (rs.next()) {
    
                Book b = new Book(
                        rs.getInt("book_id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getString("category"),
                        rs.getInt("quantity")
                );
    
                list.add(b);
            }
    
        } catch (Exception e) {
            e.printStackTrace();
        }
    
        return list;
    }
    
    public void returnBook(int transactionId) {

        String getBookId =
                "SELECT book_id FROM transactions WHERE transaction_id = ? AND status = 'ISSUED'";
    
        String updateTxn =
                "UPDATE transactions SET return_date = CURDATE(), status = 'RETURNED' WHERE transaction_id = ?";
    
        String updateBook =
                "UPDATE books SET quantity = quantity + 1 WHERE book_id = ?";
    
        try (Connection con = DBConnection.getConnection()) {
    
            PreparedStatement ps1 = con.prepareStatement(getBookId);
            ps1.setInt(1, transactionId);
            ResultSet rs = ps1.executeQuery();
    
            if (!rs.next()) {
                System.out.println("Invalid transaction ID or already returned.");
                return;
            }
    
            int bookId = rs.getInt("book_id");
    
            PreparedStatement ps2 = con.prepareStatement(updateTxn);
            ps2.setInt(1, transactionId);
            ps2.executeUpdate();
    
            PreparedStatement ps3 = con.prepareStatement(updateBook);
            ps3.setInt(1, bookId);
            ps3.executeUpdate();
    
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public boolean deleteBook(int bookId) {

        String deleteTransactions =
                "DELETE FROM transactions WHERE book_id = ?";
        String deleteBook =
                "DELETE FROM books WHERE book_id = ?";
    
        try (Connection con = DBConnection.getConnection()) {
    
            // 1. Delete related transactions first
            PreparedStatement ps1 = con.prepareStatement(deleteTransactions);
            ps1.setInt(1, bookId);
            ps1.executeUpdate();
    
            // 2. Delete the book
            PreparedStatement ps2 = con.prepareStatement(deleteBook);
            ps2.setInt(1, bookId);
            int rows = ps2.executeUpdate();
    
            return rows > 0;
    
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
}
