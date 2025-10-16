package nidula.service;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import nidula.controller.dbConnection;
import nidula.model.accountModel;


public class accountController {

	@SuppressWarnings("unused")
	private static boolean isSucess;
	private static Connection con = null;
	private static Statement stmt = null;
	private static ResultSet rs = null;
	
	//insert data function
	public static boolean insertAccount(int userId) {
		int accountNumber = createAccount.createAccountNumber();
		boolean isSuccess = false;
		try {
			//DBconncetion call
			con= dbConnection.getConnection();
			stmt = con.createStatement();
			
			//SQL query
			String sql = "INSERT INTO account(accountNumber, userId) VALUES('"+accountNumber+"', '"+userId+"')";
			int rs = stmt.executeUpdate(sql);
			
			if(rs>0) {
				isSuccess = true;
			}else {
				isSuccess =false;
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}
	
	//get all data by userId
	public static List<accountModel> getAllAccountByUserID(int userID){
		ArrayList<accountModel> accounts = new ArrayList<>();
		
		try {
			//DBconnection
			con= dbConnection.getConnection();
			stmt = con.createStatement();
			
			//Query
			String sql = "SELECT * FROM account WHERE userId = '"+userID+"'";
			
			rs = stmt.executeQuery(sql);
			
			while(rs.next()) {
				int accountNumber = rs.getInt(1);
				double balance = rs.getDouble(2);
				int user_Id = rs.getInt(3);
				
				accountModel acc = new accountModel(accountNumber, balance, user_Id);
				accounts.add(acc);
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return accounts;
	}
	
	
	//get all data by userId
		public static List<accountModel> getAllAccount(){
			ArrayList<accountModel> accounts = new ArrayList<>();
			
			try {
				//DBconnection
				con= dbConnection.getConnection();
				stmt = con.createStatement();
				
				//Query
				String sql = "SELECT * FROM account";
				
				rs = stmt.executeQuery(sql);
				
				while(rs.next()) {
					int accountNumber = rs.getInt(1);
					double balance = rs.getDouble(2);
					int userId = rs.getInt(3);
					
					accountModel acc = new accountModel(accountNumber, balance, userId);
					accounts.add(acc);
				}
			}
			catch(Exception e) {
				e.printStackTrace();
			}
			return accounts;
		}
		
		//get by id
		public static List<accountModel> getById(int accNum){
			ArrayList<accountModel> accounts = new ArrayList<>();
			
			try {
				//DBconnection
				con= dbConnection.getConnection();
				stmt = con.createStatement();
				//Query
				String sql = "SELECT * FROM account where accountNumber = '"+accNum+"'";
				
				rs = stmt.executeQuery(sql);
				
				while(rs.next()) {
					int accountNumber = rs.getInt(1);
					double balance = rs.getDouble(2);
					int userId = rs.getInt(3);
					
					accountModel account = new accountModel(accountNumber, balance, userId);
					accounts.add(account);
				}
			}
			catch(Exception e) {
				e.printStackTrace();
			}
			return accounts;
		}
		
		public static boolean deleteData(int accNum) {

			boolean isSuccess = false;
			try {
				//DBconnection
				con= dbConnection.getConnection();
				stmt = con.createStatement();
				
				//SQL Query
				String sql = "DELETE FROM account WHERE accountNumber ='"+accNum+"'";
				int rs = stmt.executeUpdate(sql);
				
				if(rs>0) {
					isSuccess = true;
				}else {
					isSuccess =false;
				}
			}catch(Exception e) {
				e.printStackTrace();
			}
			return isSuccess;
			
		}
	}
	


