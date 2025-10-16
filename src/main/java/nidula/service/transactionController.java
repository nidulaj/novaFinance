package nidula.service;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import nidula.controller.*;
import nidula.model.transactionModel;

public class transactionController {
	
	//connect DB
	private static boolean isSucess;
	private static Connection con = null;
	private static Statement stmt = null;
	private static ResultSet rs = null;
	public static int currentAccountNumber;
		
	//insert data function
	public static boolean insertData(int transactionAccNum, int beneficiaryAccNum, String beneficiaryName, String type, String date, double amount, String description) {
		boolean isSuccess = false;
		try {
			//DBconncetion call
			con= dbConnection.getConnection();
			stmt = con.createStatement();
			
			//SQL query
			String sql = "INSERT INTO transaction(transactionAccount, beneficiaryAccountNumber, beneficiaryName, type, amount, date, description) VALUES('"+transactionAccNum+"', '"+beneficiaryAccNum+"', '"+beneficiaryName+"', '"+type+"', '"+amount+"', '"+date+"', '"+description+"')";
			int rs = stmt.executeUpdate(sql);
			
			if(rs>0) {
				isSuccess = true;
			}else {
				isSuccess =false;
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}
		return isSuccess;
		
	}
	
	public static void setCurrentAccNum(int currentAccNum) {
		currentAccountNumber = currentAccNum;
	}
	
	
	
	//get by id
	public static List<transactionModel> getById(int referenceNum){
		ArrayList<transactionModel> transactions = new ArrayList<>();
		
		try {
			//DBconnection
			con= dbConnection.getConnection();
			stmt = con.createStatement();
			//Query
			String sql = "SELECT * FROM transaction where referenceNumber = '"+referenceNum+"'";
			
			rs = stmt.executeQuery(sql);
			
			while(rs.next()) {
				int transactionId = rs.getInt(1);
				int transactionAccount = rs.getInt(2);
				int beneficiaryAccNum = rs.getInt(3);
				String beneficiaryName = rs.getString(4);
				String type = rs.getString(5);
				double amount = rs.getDouble(6);
				String date = rs.getString(7);
				String description = rs.getString(8);
				
				transactionModel transaction = new transactionModel(transactionId, transactionAccount, beneficiaryAccNum, beneficiaryName, type, amount, date, description);
				transactions.add(transaction);
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return transactions;
	}
	
	//get all data
		public static List<transactionModel> getAllData(){
			ArrayList<transactionModel> transactions = new ArrayList<>();
			
			try {
				//DBconnection
				con= dbConnection.getConnection();
				stmt = con.createStatement();
				//Query
				String sql = "SELECT * FROM transaction where transactionAccount = '"+currentAccountNumber+"'";
				
				rs = stmt.executeQuery(sql);
				
				while(rs.next()) {
					int transactionId = rs.getInt(1);
					int transactionAccount = rs.getInt(2);
					int beneficiaryAccNum = rs.getInt(3);
					String beneficiaryName = rs.getString(4);
					String type = rs.getString(5);
					double amount = rs.getDouble(6);
					String date = rs.getString(7);
					String description = rs.getString(8);
					
					transactionModel transaction = new transactionModel(transactionId, transactionAccount, beneficiaryAccNum, beneficiaryName, type, amount, date, description);
					transactions.add(transaction);
				}
			}
			catch(Exception e) {
				e.printStackTrace();
			}
			return transactions;
		}
	
	public static List<transactionModel> getAllscheduledTransactions(){
		ArrayList<transactionModel> scheduledTransactions = new ArrayList<>();
		
		try {
			//DBconnection
			con= dbConnection.getConnection();
			stmt = con.createStatement();
			//Query
			String sql = "SELECT * FROM transaction WHERE type = 'scheduled' AND transactionAccount = '"+currentAccountNumber+"'";
			
			rs = stmt.executeQuery(sql);
			
			while(rs.next()) {
				int transactionId = rs.getInt(1);
				int transactionAccount = rs.getInt(2);
				int beneficiaryAccNum = rs.getInt(3);
				String beneficiaryName = rs.getString(4);
				String type = rs.getString(5);
				double amount = rs.getDouble(6);
				String date = rs.getString(7);
				String description = rs.getString(8);
				
				transactionModel transaction = new transactionModel(transactionId, transactionAccount, beneficiaryAccNum, beneficiaryName, type, amount, date, description);
				scheduledTransactions.add(transaction);
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return scheduledTransactions;
	}
	
	//UPDATE data
		public static boolean updatedata(int referenceNum, int beneficiaryAccNum, String beneficiaryName, String type, String date, double amount, String description) {
			
			boolean isSuccess = false;
			try {
				//DBconnection
				con= dbConnection.getConnection();
				stmt = con.createStatement();
				
				//SQL Query
				String sql = "UPDATE transaction SET beneficiaryAccountNumber='"+beneficiaryAccNum+"', beneficiaryName='"+beneficiaryName+"', date='"+date+"', amount='"+amount+"', description='"+description+"' WHERE referenceNumber ='"+referenceNum+"'";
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
		
		//DELETE data
		public static boolean deleteData(int referenceNum) {

			boolean isSuccess = false;
			try {
				//DBconnection
				con= dbConnection.getConnection();
				stmt = con.createStatement();
				
				//SQL Query
				String sql = "DELETE FROM transaction WHERE referenceNumber ='"+referenceNum+"'";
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
		
		public static void validateSuffientBalance(double amount, int transactionAccNum) throws nidula.servlet.InsufficientFundsException {
			double balance = 0;
			try {
				//DBconnection
				con= dbConnection.getConnection();
				stmt = con.createStatement();
				
				//SQL Query
				String sql = "SELECT balance FROM account WHERE accountNumber = '"+transactionAccNum+"' ";
				rs = stmt.executeQuery(sql);
				if (rs.next()) {
				    balance = rs.getDouble("balance"); // or rs.getInt(1)
				}

				
				if(amount > balance) {
					throw new nidula.servlet.InsufficientFundsException("Insufficient balance to complete transaction.");
				}
				
				
			}catch(SQLException e) {
				e.printStackTrace();
			}
		}
		
		public static void validateBeneficiaryAccNum(int accNum) throws nidula.servlet.AccountNotFoundException {
			ArrayList<Integer> currentAccounts = new ArrayList<>();
			currentAccounts = createAccount.getCurrentAccountNumbers();
			
			if(!currentAccounts.contains(accNum)) {
				throw new nidula.servlet.AccountNotFoundException("Beneficiary account is not available");
			}
		}
}
