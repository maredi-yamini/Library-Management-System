package ui;

import dao.BookDAO;

import javax.swing.*;
import java.awt.*;

public class IssueBookFrame extends JFrame {

    public IssueBookFrame() {

        setTitle("Issue Book");
        setSize(350, 250);
        setLocationRelativeTo(null);
        setResizable(false);


        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        panel.setBackground(Color.WHITE);

        JTextField bookIdField = new JTextField();
        JTextField memberIdField = new JTextField();

        JButton issueBtn = new JButton("Issue Book");

        panel.add(new JLabel("Book ID:"));
        panel.add(bookIdField);

        panel.add(new JLabel("Member ID:"));
        panel.add(memberIdField);

        panel.add(new JLabel());
        panel.add(issueBtn);

        add(panel);

        issueBtn.addActionListener(e -> {
            try {
                int bookId = Integer.parseInt(bookIdField.getText());
                int memberId = Integer.parseInt(memberIdField.getText());

                BookDAO dao = new BookDAO();
                dao.issueBook(bookId, memberId);

                JOptionPane.showMessageDialog(this,
                        "Book issued successfully!");

                dispose();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                        "Invalid input!",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}
