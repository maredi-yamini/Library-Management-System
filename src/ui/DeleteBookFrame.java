package ui;

import dao.BookDAO;

import javax.swing.*;
import java.awt.*;

public class DeleteBookFrame extends JFrame {

    public DeleteBookFrame() {

        setTitle("Delete Book");
        setSize(350, 200);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel(new GridLayout(2, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        panel.setBackground(Color.WHITE);

        JTextField bookIdField = new JTextField();
        JButton deleteBtn = new JButton("Delete Book");

        panel.add(new JLabel("Book ID:"));
        panel.add(bookIdField);
        panel.add(new JLabel());
        panel.add(deleteBtn);

        add(panel);

        deleteBtn.addActionListener(e -> {
            try {
                int bookId = Integer.parseInt(bookIdField.getText());

                BookDAO dao = new BookDAO();
                boolean deleted = dao.deleteBook(bookId);

                if (deleted) {
                    JOptionPane.showMessageDialog(this,
                            "Book deleted successfully!");
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this,
                            "Book ID not found!",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                        "Invalid Book ID!",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}
