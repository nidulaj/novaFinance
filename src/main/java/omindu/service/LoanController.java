package omindu.service;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import omindu.controller.DBConnection;
import omindu.model.LoanModel;

public class LoanController {

    // Insert data
    public static boolean insertData(String fullName, String accountNumber, String email, String phone,
                                     String loanType, String loanAmount, String loanTerm, String purpose,
                                     String employmentStatus, String income) {
        boolean isSuccess = false;

        try (Connection con = DBConnection.getConnection();
             Statement stmt = con.createStatement()) {

            String sql = String.format("INSERT INTO loan_applications (fullName, accountNumber, email, phone, loanType, loanAmount, loanTerm, purpose, employmentStatus, income) " +
                    "VALUES ('%s', '%s', '%s', '%s', '%s', '%s', '%s', '%s', '%s', '%s')",
                    fullName, accountNumber, email, phone, loanType, loanAmount, loanTerm, purpose, employmentStatus, income);

            int result = stmt.executeUpdate(sql);
            isSuccess = result > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return isSuccess;
    }

    // Get by ID
    public static List<LoanModel> getById(String applicationId) {
        List<LoanModel> loanApplications = new ArrayList<>();

        if (applicationId == null || applicationId.isEmpty()) {
            System.out.println("Error: application_id is null or empty.");
            return loanApplications;
        }

        try {
            int convertedID = Integer.parseInt(applicationId);

            try (Connection con = DBConnection.getConnection();
                 Statement stmt = con.createStatement()) {

                String sql = String.format("SELECT * FROM loan_applications WHERE Application_id = %d", convertedID);
                try (ResultSet rs = stmt.executeQuery(sql)) {
                    while (rs.next()) {
                        LoanModel loan = new LoanModel(
                                rs.getInt("Application_id"),
                                rs.getString("fullName"),
                                rs.getString("accountNumber"),
                                rs.getString("email"),
                                rs.getString("phone"),
                                rs.getString("loanType"),
                                rs.getString("loanAmount"),
                                rs.getString("loanTerm"),
                                rs.getString("purpose"),
                                rs.getString("employmentStatus"),
                                rs.getString("income")
                        );
                        loanApplications.add(loan);
                    }
                }
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid application_id format. Must be a number.");
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return loanApplications;
    }

    // Get all loans
    public static List<LoanModel> getAllLoans() {
        List<LoanModel> loanApplications = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM loan_applications")) {

            while (rs.next()) {
                LoanModel loan = new LoanModel(
                        rs.getInt("Application_id"),
                        rs.getString("fullName"),
                        rs.getString("accountNumber"),
                        rs.getString("email"),
                        rs.getString("phone"),
                        rs.getString("loanType"),
                        rs.getString("loanAmount"),
                        rs.getString("loanTerm"),
                        rs.getString("purpose"),
                        rs.getString("employmentStatus"),
                        rs.getString("income")
                );
                loanApplications.add(loan);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return loanApplications;
    }

    // Update data
    public static boolean updateData(String Application_id, String fullName, String accountNumber, String email,
                                     String phone, String loanType, String loanAmount, String loanTerm,
                                     String purpose, String employmentStatus, String income) {
        boolean isSuccess = false;

        if (Application_id == null || Application_id.isEmpty()) {
            System.out.println("Error: application_id is null or empty.");
            return false;
        }

        try {
            int convertedID = Integer.parseInt(Application_id);

            try (Connection con = DBConnection.getConnection();
                 Statement stmt = con.createStatement()) {

                String sql = String.format("UPDATE loan_applications SET fullName='%s', accountNumber='%s', email='%s', phone='%s', " +
                                "loanType='%s', loanAmount='%s', loanTerm='%s', purpose='%s', employmentStatus='%s', income='%s' " +
                                "WHERE Application_id=%d",
                        fullName, accountNumber, email, phone, loanType, loanAmount, loanTerm, purpose, employmentStatus, income, convertedID);

                int result = stmt.executeUpdate(sql);
                isSuccess = result > 0;
            }

        } catch (NumberFormatException e) {
            System.out.println("Error: Cannot parse application_id to integer.");
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return isSuccess;
    }

    // Delete data
    public static boolean deleteData(String applicationId) {
        boolean isSuccess = false;

        if (applicationId == null || applicationId.isEmpty()) {
            System.out.println("Error: application_id is null or empty.");
            return false;
        }

        try {
            int convertedID = Integer.parseInt(applicationId);

            try (Connection con = DBConnection.getConnection();
                 Statement stmt = con.createStatement()) {

                String sql = String.format("DELETE FROM loan_applications WHERE Application_id=%d", convertedID);
                int result = stmt.executeUpdate(sql);
                isSuccess = result > 0;
            }

        } catch (NumberFormatException e) {
            System.out.println("Error: Cannot parse application_id to integer.");
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return isSuccess;
    }
}