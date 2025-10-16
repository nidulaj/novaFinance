package nidula.model;

public class accountModel {

	private int accountNumber;
	private double balance;
	private int userId;
	
	public accountModel(int accountNumber, double balance, int userId) {
		this.accountNumber = accountNumber;
		this.balance = balance;
		this.userId = userId;
	}

	public int getAccountNumber() {
		return accountNumber;
	}

	public double getBalance() {
		return balance;
	}

	public int getUserId() {
		return userId;
	}

	public void setAccountNumber(int accountNumber) {
		this.accountNumber = accountNumber;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}
}
