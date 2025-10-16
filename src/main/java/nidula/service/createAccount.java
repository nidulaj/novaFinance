package nidula.service;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Random;

import nidula.controller.*;

public class createAccount {
	
	private static boolean isSucess;
	private static Connection con = null;
	private static Statement stmt = null;
	private static ResultSet rs = null;
	
	public static int createAccountNumber() {
	    int result;
	    ArrayList<Integer> currentNumbers = getCurrentAccountNumbers();
	    do {
	        Random random = new Random();
	        result = random.nextInt(100000000); 
	    } while(currentNumbers.contains(result));

	    return result;
	}

	
	public static ArrayList<Integer> getCurrentAccountNumbers() {
		ArrayList<Integer> currentNumbers = new ArrayList<>();
		try {
			//DBconnection
			con= dbConnection.getConnection();
			stmt = con.createStatement();
			
			//Query
			String sql = "SELECT accountNumber FROM account";
			
			rs = stmt.executeQuery(sql);
			
			while(rs.next()) {
				int accountNumber = rs.getInt(1);
				currentNumbers.add(accountNumber);
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return currentNumbers;
	}
	


	
}
