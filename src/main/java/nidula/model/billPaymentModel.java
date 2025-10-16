package nidula.model;

public class billPaymentModel {

	private int referenceNumber;
	private int transactionAccount;
	private String billType;
	private int billNumber;
	private double amount;
	
	public billPaymentModel(int referenceNumber, int transactionAccount, String billType, int billNumber,double amount) {
		this.referenceNumber = referenceNumber;
		this.transactionAccount = transactionAccount;
		this.billType = billType;
		this.billNumber = billNumber;
		this.amount = amount;
	}

	public int getReferenceNumber() {
		return referenceNumber;
	}

	public int getTransactionAccount() {
		return transactionAccount;
	}

	public String getBillType() {
		return billType;
	}

	public int getBillNumber() {
		return billNumber;
	}

	public double getAmount() {
		return amount;
	}

	public void setReferenceNumber(int referenceNumber) {
		this.referenceNumber = referenceNumber;
	}

	public void setTransactionAccount(int transactionAccount) {
		this.transactionAccount = transactionAccount;
	}

	public void setBillType(String billType) {
		this.billType = billType;
	}

	public void setBillNumber(int billNumber) {
		this.billNumber = billNumber;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	
	
	
	
}
