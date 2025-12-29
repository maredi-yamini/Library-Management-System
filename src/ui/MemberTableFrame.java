package ui;

import dao.MemberDAO;
import model.Member;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class MemberTableFrame extends JFrame {

    public MemberTableFrame() {

        setTitle("Library Members");
        setSize(600, 350);
        setLocationRelativeTo(null);
        setResizable(false);


        String[] columns = {"ID", "Name", "Email"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setRowHeight(24);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        table.setEnabled(false);


        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        loadMembers(model);
    }

    private void loadMembers(DefaultTableModel model) {

        MemberDAO dao = new MemberDAO();
        List<Member> members = dao.getAllMembers();

        for (Member m : members) {
            model.addRow(new Object[]{
                    m.getMemberId(),
                    m.getName(),
                    m.getEmail()
            });
        }
    }
}
