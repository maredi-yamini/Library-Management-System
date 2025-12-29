package ui;

import dao.BookDAO;
import model.Book;

import javax.swing.*;
import java.awt.*;

public class AddBookFrame extends JFrame {

    public AddBookFrame() {

        setTitle("Add New Book");
        setSize(400, 350);
        setLocationRelativeTo(null);
        setResizable(false);


        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        panel.setBackground(Color.WHITE);

        JTextField titleField = new JTextField();
        JTextField authorField = new JTextField();
        JTextField categoryField = new JTextField();
        JTextField quantityField = new JTextField();

        JButton addButton = new JButton("Add Book");

        panel.add(new JLabel("Title:"));
        panel.add(titleField);

        panel.add(new JLabel("Author:"));
        panel.add(authorField);

        panel.add(new JLabel("Category:"));
        panel.add(categoryField);

        panel.add(new JLabel("Quantity:"));
        panel.add(quantityField);

        panel.add(new JLabel());
        panel.add(addButton);

        add(panel);

        addButton.addActionListener(e -> {

            try {
                String title = titleField.getText();
                String author = authorField.getText();
                String category = categoryField.getText();
                int quantity = Integer.parseInt(quantityField.getText());

                Book book = new Book(title, author, category, quantity);
                BookDAO dao = new BookDAO();
                dao.addBook(book);

                JOptionPane.showMessageDialog(this,
                        "Book added successfully!");

                dispose(); // close window

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                        "Invalid input!",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}
