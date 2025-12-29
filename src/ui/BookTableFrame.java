package ui;

import dao.BookDAO;
import model.Book;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class BookTableFrame extends JFrame {

    public BookTableFrame() {

        setTitle("Library Books");
        setSize(700, 400);
        setLocationRelativeTo(null);
        setResizable(false);


        String[] columns = {"ID", "Title", "Author", "Category", "Quantity"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setRowHeight(24);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        table.setEnabled(false);


        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        loadBooks(model);
    }

    private void loadBooks(DefaultTableModel model) {

        BookDAO dao = new BookDAO();
        List<Book> books = dao.getAllBooks(); // uses your existing DAO

        for (Book b : books) {
            model.addRow(new Object[]{
                    b.getBookId(),
                    b.getTitle(),
                    b.getAuthor(),
                    b.getCategory(),
                    b.getQuantity()
            });
        }
    }
}
