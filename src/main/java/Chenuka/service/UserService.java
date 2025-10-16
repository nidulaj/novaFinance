package Chenuka.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import Chenuka.controller.UserController_DB;
import Chenuka.usermodel.UserModel;
import Chenuka.userservlet.LoginValidationException;

public class UserService {
//insert
    public static boolean insertData(String name, String gmail, String password, String phone, 
                                  String securityQuestion, String securityAnswer) {
        boolean isSuccess = false;
        try (Connection con = Chenuka.controller.UserController_DB.getConnection()) {
            String sql = "INSERT INTO user (name, email, password, phone, security_question, security_answer) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, gmail);
            ps.setString(3, password);
            ps.setString(4, phone);
            ps.setString(5, securityQuestion);
            ps.setString(6, securityAnswer);
            isSuccess = ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return isSuccess;
    }
//validate
    public static List<UserModel> loginValidate(String email, String password) throws LoginValidationException {
        List<UserModel> userList = new ArrayList<>();
        
        if (email == null || email.trim().isEmpty() || password == null || password.trim().isEmpty()) {
            throw new LoginValidationException("Email and password cannot be empty");
        }

        try (Connection con = Chenuka.controller.UserController_DB.getConnection()) {
            String sql = "SELECT * FROM user WHERE email = ?";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, email);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        UserModel user = new UserModel(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("email"),
                            rs.getString("password"),
                            rs.getString("phone"),
                            rs.getString("security_question"),
                            rs.getString("security_answer")
                        );
                        userList.add(user);
                    }
                }
            }
        } catch (Exception e) {
            throw new LoginValidationException("Database error during login validation", e);
        }
        
        return userList;
    }

//profile
    public static List<UserModel> userProfile(String id) {
        List<UserModel> userList = new ArrayList<>();
        try (Connection con = UserController_DB.getConnection()) {
            String sql = "SELECT * FROM user WHERE id = ?";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, Integer.parseInt(id));
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        UserModel user = new UserModel(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("email"),
                            rs.getString("password"),
                            rs.getString("phone"),
                            rs.getString("security_question"),
                            rs.getString("security_answer")
                        );
                        userList.add(user);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return userList;
    }
//update
    public static boolean updateProfile(String id, String name, String gmail, String password, 
                                      String phone, String securityQuestion, String securityAnswer) {
        boolean isSuccess = false;
        try (Connection con = UserController_DB.getConnection()) {
            String sql = "UPDATE user SET name = ?, email = ?, password = ?, phone = ?, " +
                        "security_question = ?, security_answer = ? WHERE id = ?";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, name);
                ps.setString(2, gmail);
                ps.setString(3, password);
                ps.setString(4, phone);
                ps.setString(5, securityQuestion);
                ps.setString(6, securityAnswer);
                ps.setInt(7, Integer.parseInt(id));
                isSuccess = ps.executeUpdate() > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return isSuccess;
    }
//get id
    public static UserModel getUserById(String id) {
        UserModel user = null;
        try (Connection con = UserController_DB.getConnection()) {
            String sql = "SELECT * FROM user WHERE id = ?";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, Integer.parseInt(id));
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        user = new UserModel(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("email"),
                            rs.getString("password"),
                            rs.getString("phone"),
                            rs.getString("security_question"),
                            rs.getString("security_answer")
                        );
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return user;
    }
//delete
    public static boolean deleteData(String id) {
        boolean isDeleted = false;
        try (Connection con = UserController_DB.getConnection()) {
            String sql = "DELETE FROM user WHERE id = ?";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, Integer.parseInt(id));
                isDeleted = ps.executeUpdate() > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return isDeleted;
    }
//get all
    public static List<UserModel> getAllUsers() {
        List<UserModel> userList = new ArrayList<>();
        try (Connection con = UserController_DB.getConnection()) {
            String sql = "SELECT * FROM user";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        UserModel user = new UserModel(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("email"),
                            rs.getString("password"),
                            rs.getString("phone"),
                            rs.getString("security_question"),
                            rs.getString("security_answer")
                        );
                        userList.add(user);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return userList;
    }
//search
    public static List<UserModel> searchUsers(String keyword) {
        List<UserModel> userList = new ArrayList<>();
        try (Connection con = UserController_DB.getConnection()) {
            String sql = "SELECT * FROM user WHERE name LIKE ? OR email LIKE ? OR phone LIKE ?";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                String searchPattern = "%" + keyword + "%";
                ps.setString(1, searchPattern);
                ps.setString(2, searchPattern);
                ps.setString(3, searchPattern);
                
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        UserModel user = new UserModel(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("email"),
                            rs.getString("password"),
                            rs.getString("phone"),
                            rs.getString("security_question"),
                            rs.getString("security_answer")
                        );
                        userList.add(user);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return userList;
    }
//email check
    public static boolean isEmailExists(String email) {
        boolean exists = false;
        try (Connection con = UserController_DB.getConnection()) {
            String sql = "SELECT * FROM user WHERE email = ?";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, email);
                try (ResultSet rs = ps.executeQuery()) {
                    exists = rs.next();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return exists;
    }
    //question
    public static String getSecurityQuestion(String email) {
        String question = null;
        try (Connection con = UserController_DB.getConnection()) {
            String sql = "SELECT security_question FROM user WHERE email = ?";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, email);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        question = rs.getString("security_question");
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return question;
    }
    //question validate
    public static boolean validateSecurityAnswer(String email, String answer) {
        boolean isValid = false;
        try (Connection con = UserController_DB.getConnection()) {
            String sql = "SELECT * FROM user WHERE email = ? AND security_answer = ?";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, email);
                ps.setString(2, answer);
                try (ResultSet rs = ps.executeQuery()) {
                    isValid = rs.next();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return isValid;
    }
    //password update
    public static boolean updatePassword(String email, String newPassword) {
        boolean isUpdated = false;
        try (Connection con = UserController_DB.getConnection()) {
            String sql = "UPDATE user SET password = ? WHERE email = ?";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, newPassword);
                ps.setString(2, email);
                isUpdated = ps.executeUpdate() > 0;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return isUpdated;
    }

//business logic
public class LoginAttemptService {
    private static final int MAX_ATTEMPTS = 5;
    private static final long LOCK_TIME = 30 * 60 * 1000; // 30 minutes in milliseconds
    private static Map<String, Integer> attemptsCache = new HashMap<>();
    private static Map<String, Long> lockedAccounts = new HashMap<>();

    public static void loginSucceeded(String email) {
        attemptsCache.remove(email);
        lockedAccounts.remove(email);
    }

    public static void loginFailed(String email) {
        int attempts = attemptsCache.getOrDefault(email, 0) + 1;
        attemptsCache.put(email, attempts);
        
        if (attempts >= MAX_ATTEMPTS) {
            lockedAccounts.put(email, System.currentTimeMillis());
        }
    }
//check account lock time
    public static boolean isAccountLocked(String email) {
        if (lockedAccounts.containsKey(email)) {
            long lockTime = lockedAccounts.get(email);
            if (System.currentTimeMillis() - lockTime < LOCK_TIME) {
                return true;
            } else {
                lockedAccounts.remove(email);
                attemptsCache.remove(email);
                return false;
            }
        }
        return false;
    }
//attempt time
    public static int getRemainingAttempts(String email) {
        return MAX_ATTEMPTS - attemptsCache.getOrDefault(email, 0);
    }
}
}