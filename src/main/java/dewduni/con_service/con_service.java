package dewduni.con_service;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import dewduni.con_model.con_Model;

public class con_service {

    // Insert Data Function
	public static boolean insertData(String fullName, String email, String phoneNumber, 
            String accountNumber, String subject, String message) {
boolean isSuccess = false;

// Validate required fields
if (fullName == null || fullName.isEmpty() || 
email == null || email.isEmpty() || 
subject == null || subject.isEmpty() || 
message == null || message.isEmpty()) {
return false;
}

try (Connection con = dewduni.con_controller.con_DB_controller.getConnection()) {
String sql = "INSERT INTO inquiries (full_name, email, phone_number, account_number, subject, message) " +
"VALUES (?, ?, ?, ?, ?, ?)";
try (PreparedStatement stmt = con.prepareStatement(sql)) {
stmt.setString(1, fullName);
stmt.setString(2, email);
stmt.setString(3, phoneNumber != null ? phoneNumber : "");
stmt.setString(4, accountNumber != null ? accountNumber : "");
stmt.setString(5, subject);
stmt.setString(6, message);

int rowsAffected = stmt.executeUpdate();
isSuccess = rowsAffected > 0;
}
} catch (SQLException e) {
e.printStackTrace();
// Consider logging the error properly
}
return isSuccess;
}
    // Get All Data
    public static List<con_Model> getAllInquiries() {
        List<con_Model> inquiries = new ArrayList<>();
        try (Connection con = dewduni.con_controller.con_DB_controller.getConnection()) {
            String sql = "SELECT * FROM inquiries";
            try (Statement stmt = con.createStatement();
                 ResultSet rs = stmt.executeQuery(sql)) {
                while (rs.next()) {
                    int inquiryId = rs.getInt("inquiry_id");
                    String fullName = rs.getString("full_name");
                    String email = rs.getString("email");
                    String phoneNumber = rs.getString("phone_number");
                    String accountNumber = rs.getString("account_number");
                    String subject = rs.getString("subject");
                    String message = rs.getString("message");
                    String submittedAt = rs.getString("submitted_at");

                    inquiries.add(new con_Model(inquiryId, fullName, email, phoneNumber, 
                                                 accountNumber, subject, message, submittedAt));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return inquiries;
    }

    // Get By ID
    public static con_Model getById(int inquiryId) {
        con_Model inquiry = null;
        try (Connection con = dewduni.con_controller.con_DB_controller.getConnection()) {
            String sql = "SELECT * FROM inquiries WHERE inquiry_id = ?";
            try (PreparedStatement stmt = con.prepareStatement(sql)) {
                stmt.setInt(1, inquiryId);
                try (ResultSet rs = stmt.executeQuery()) {
                    if (rs.next()) {
                        String fullName = rs.getString("full_name");
                        String email = rs.getString("email");
                        String phoneNumber = rs.getString("phone_number");
                        String accountNumber = rs.getString("account_number");
                        String subject = rs.getString("subject");
                        String message = rs.getString("message");
                        String submittedAt = rs.getString("submitted_at");

                        inquiry = new con_Model(inquiryId, fullName, email, phoneNumber, 
                                                accountNumber, subject, message, submittedAt);
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return inquiry;
    }

    // Update Data
    public static boolean updateData(int inquiryId, String fullName, String email, String phoneNumber,
                                      String accountNumber, String subject, String message) {
        boolean isUpdated = false;
        try (Connection con = dewduni.con_controller.con_DB_controller.getConnection()) {
            String sql = "UPDATE inquiries SET full_name=?, email=?, phone_number=?, account_number=?, subject=?, message=? WHERE inquiry_id=?";
            try (PreparedStatement stmt = con.prepareStatement(sql)) {
                stmt.setString(1, fullName);
                stmt.setString(2, email);
                stmt.setString(3, phoneNumber);
                stmt.setString(4, accountNumber);
                stmt.setString(5, subject);
                stmt.setString(6, message);
                stmt.setInt(7, inquiryId);

                int rowsAffected = stmt.executeUpdate();
                isUpdated = rowsAffected > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return isUpdated;
    }

    // Delete Data
    public static boolean deleteData(int inquiryId) {
        boolean isDeleted = false;
        try (Connection con = dewduni.con_controller.con_DB_controller.getConnection()) {
            String sql = "DELETE FROM inquiries WHERE inquiry_id = ?";
            try (PreparedStatement stmt = con.prepareStatement(sql)) {
                stmt.setInt(1, inquiryId);
                int rowsAffected = stmt.executeUpdate();
                isDeleted = rowsAffected > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return isDeleted;
    }
}
