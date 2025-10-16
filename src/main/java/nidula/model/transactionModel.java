package nidula.model;

public class transactionModel {

	private int referenceNumber;
	private int transactionAccount;
	private int beneficiaryAccountNumber;
	private String beneficiaryName;
	private String type;
	private double amount;
	private String date;
	private String description;
	
	public transactionModel(int referenceNumber, int transactionAccount, int beneficiaryAccountNumber, String beneficiaryName, String type, double amount,String date, String description) {
		this.referenceNumber = referenceNumber;
		this.transactionAccount = transactionAccount;
		this.beneficiaryAccountNumber = beneficiaryAccountNumber;
		this.beneficiaryName = beneficiaryName;
		this.type = type;
		this.amount = amount;
		this.date = date;
		this.description = description;
	}

	public int getReferenceNumber() {
		return referenceNumber;
	}

	public int getTransactionAccount() {
		return transactionAccount;
	}

	public int getBeneficiaryAccountNumber() {
		return beneficiaryAccountNumber;
	}

	public String getBeneficiaryName() {
		return beneficiaryName;
	}

	public String getType() {
		return type;
	}

	public double getAmount() {
		return amount;
	}

	public String getDate() {
		return date;
	}

	public String getDescription() {
		return description;
	}

	public void setReferenceNumber(int referenceNumber) {
		this.referenceNumber = referenceNumber;
	}

	public void setTransactionAccount(int transactionAccount) {
		this.transactionAccount = transactionAccount;
	}

	public void setBeneficiaryAccountNumber(int beneficiaryAccountNumber) {
		this.beneficiaryAccountNumber = beneficiaryAccountNumber;
	}

	public void setBeneficiaryName(String beneficiaryName) {
		this.beneficiaryName = beneficiaryName;
	}

	public void setType(String type) {
		this.type = type;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	
	
	
	
	
}
