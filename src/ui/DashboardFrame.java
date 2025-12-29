package ui;

import javax.swing.*;
import java.awt.*;

public class DashboardFrame extends JFrame {

    public DashboardFrame() {

        setTitle("Library Management System - Dashboard");
        setSize(520, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);   // ✅ IMPORTANT FIX

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(8, 1, 15, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 60, 30, 60));
        panel.setBackground(Color.WHITE);

        JLabel welcome = new JLabel("Library Management System", SwingConstants.CENTER);
        welcome.setFont(new Font("Segoe UI", Font.BOLD, 18));

        JButton viewBooksBtn = createButton("View Books");
        JButton addBookBtn = createButton("Add Book");
        JButton issueBookBtn = createButton("Issue Book");
        JButton returnBookBtn = createButton("Return Book");
        JButton viewMembersBtn = createButton("View Members");
        JButton deleteBookBtn = createButton("Delete Book");
        JButton exitBtn = createButton("Exit");

        panel.add(welcome);
        panel.add(viewBooksBtn);
        panel.add(addBookBtn);
        panel.add(issueBookBtn);
        panel.add(returnBookBtn);
        panel.add(viewMembersBtn);
        panel.add(deleteBookBtn);
        panel.add(exitBtn);

        add(panel);

        viewBooksBtn.addActionListener(e -> new BookTableFrame().setVisible(true));
        addBookBtn.addActionListener(e -> new AddBookFrame().setVisible(true));
        issueBookBtn.addActionListener(e -> new IssueBookFrame().setVisible(true));
        returnBookBtn.addActionListener(e -> new ReturnBookFrame().setVisible(true));
        viewMembersBtn.addActionListener(e -> new MemberTableFrame().setVisible(true));
        deleteBookBtn.addActionListener(e -> new DeleteBookFrame().setVisible(true));    
        exitBtn.addActionListener(e -> System.exit(0));
    }

    private JButton createButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        btn.setFocusPainted(false);
        btn.setBackground(new Color(0, 123, 255));
        btn.setForeground(Color.WHITE);
        return btn;
    }
}
