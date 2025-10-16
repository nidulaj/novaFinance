package nidula.service;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import nidula.controller.*;
import nidula.model.billPaymentModel;


public class billPaymentController {

	//connect DB
	private static boolean isSucess;
	private static Connection con = null;
	private static Statement stmt = null;
	private static ResultSet rs = null;
	public static int currentAccountNumber;
		
	//insert data function
	public static boolean insertData(int transactionAccNum, String billType, int billNumber, double amount) {
		boolean isSuccess = false;
		try {
			//DBconncetion call
			con= dbConnection.getConnection();
			stmt = con.createStatement();

			//SQL query
			String sql = "INSERT INTO billPayment(transactionAccount, billType, billNumber,amount) VALUES('"+transactionAccNum+"', '"+billType+"', '"+billNumber+"', '"+amount+"')";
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
	
	public static void setCurrentAccNum(int currentAccNum) {
		currentAccountNumber = currentAccNum;
	}
	
	//get all data
	public static List<billPaymentModel> getAllData(){
		ArrayList<billPaymentModel> billPayments = new ArrayList<>();
		
		try {
			//DBconnection
			con= dbConnection.getConnection();
			stmt = con.createStatement();
			//Query
			String sql = "SELECT * FROM billPayment where transactionAccount = '"+currentAccountNumber+"'";
			
			rs = stmt.executeQuery(sql);
			
			while(rs.next()) {
				int referenceNumber = rs.getInt(1);
				int transactionAccount = rs.getInt(2);
				String BillType = rs.getString(3);
				int billNumber = rs.getInt(4);
				double amount = rs.getDouble(5);
				
				billPaymentModel billPayment = new billPaymentModel(referenceNumber, transactionAccount, BillType, billNumber, amount);
				billPayments.add(billPayment);
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return billPayments;
	}
}
