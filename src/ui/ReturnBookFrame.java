package ui;

import dao.BookDAO;

import javax.swing.*;
import java.awt.*;

public class ReturnBookFrame extends JFrame {

    public ReturnBookFrame() {

        setTitle("Return Book");
        setSize(350, 200);
        setLocationRelativeTo(null);
        setResizable(false);


        JPanel panel = new JPanel(new GridLayout(2, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        panel.setBackground(Color.WHITE);

        JTextField txnIdField = new JTextField();
        JButton returnBtn = new JButton("Return Book");

        panel.add(new JLabel("Transaction ID:"));
        panel.add(txnIdField);
        panel.add(new JLabel());
        panel.add(returnBtn);

        add(panel);

        returnBtn.addActionListener(e -> {
            try {
                int txnId = Integer.parseInt(txnIdField.getText());

                BookDAO dao = new BookDAO();
                dao.returnBook(txnId);

                JOptionPane.showMessageDialog(this,
                        "Book returned successfully!");

                dispose();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                        "Invalid transaction ID!",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}
