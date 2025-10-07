package dao;

import model.Books;
import model.Members;
import mySQL.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MemberDAO {
    public MemberDAO() {

    }

    public List<Members> getAllMembers() {
        List<Members> members = new ArrayList<>();
        String sql = "SELECT * FROM members";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Members member = new Members(
                        rs.getInt("MemberID"),
                        rs.getString("Name"),
                        rs.getString("Email"),
                        rs.getString("Phone")
                );
                members.add(member);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return members;
    }

    public void addMember(String name, String email, String phone) {
        String sql = "INSERT INTO members (Name, Email, Phone) VALUES (?, ?, ?)";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, name);
            stmt.setString(2, email);
            stmt.setString(3, phone);

            stmt.executeUpdate();

            System.out.println("Member added: " + name);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Books> getBorrowedBooks(int memberID) {
        List<Books> books = new ArrayList<>();
        String sql = "SELECT * FROM books WHERE MemberID = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql))   {
            stmt.setInt(1 , memberID);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Books book = new Books(
                        rs.getInt("BookID"),
                        rs.getInt("MemberID"),
                        rs.getString("Title"),
                        rs.getString("Author")
                        );
                books.add(book);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return books;
    }
    private Connection connection;
    public MemberDAO(Connection connection) {
        this.connection = connection;
    }
    public boolean memberExist(int memberID)  {
        String sql = "SELECT 1 FROM members WHERE MemberID = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, memberID);
            ResultSet rs = stmt.executeQuery();
            return  rs.next();
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
//    public void deleteMember(int MemberID) {
//        String sql = "DELETE FROM members WHERE MemberID = ?";
//
//        try (Connection conn = DBUtil.getConnection();
//             PreparedStatement stmt = conn.prepareStatement(sql)){
//            stmt.setInt(1, MemberID);
//            stmt.executeUpdate();
//
//            System.out.println("Member deleted with ID: " + MemberID);
//
//        } catch (SQLException e) {
//            e.printStackTrace();        }
//    }
}
