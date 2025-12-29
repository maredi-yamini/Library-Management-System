package dao;

import db.DBConnection;
import model.Member;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class MemberDAO {

    public void addMember(Member member) {
        String sql = "INSERT INTO members (name, email) VALUES (?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, member.getName());
            ps.setString(2, member.getEmail());
            ps.executeUpdate();
            System.out.println("Member added successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewMembers() {
        String sql = "SELECT * FROM members";

        try (Connection con = DBConnection.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("\n--- Library Members ---");
            while (rs.next()) {
                System.out.println(
                    rs.getInt("member_id") + " | " +
                    rs.getString("name") + " | " +
                    rs.getString("email")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean memberExists(int memberId) {
        String sql = "SELECT 1 FROM members WHERE member_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, memberId);
            return ps.executeQuery().next();
        } catch (Exception e) {
            return false;
        }
    }

    public List<Member> getAllMembers() {

        List<Member> list = new ArrayList<>();
        String sql = "SELECT * FROM members";
    
        try (Connection con = DBConnection.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
    
            while (rs.next()) {
                Member m = new Member(
                        rs.getInt("member_id"),
                        rs.getString("name"),
                        rs.getString("email")
                );
                list.add(m);
            }
    
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
    
}
