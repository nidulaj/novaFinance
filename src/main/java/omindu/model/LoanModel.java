package omindu.model;

public class LoanModel {
	private int Application_id;
	private String fullName;
	private String accountNumber;
	private String email;
	private String phone;
	private String loanType;
	private String loanAmount;
	private String loanTerm;
	private String purpose;
	private String employmentStatus;
	private String income;
	
	
	public LoanModel(int Application_id, String fullName, String accountNumber, String email, String phone,
			String loanType, String loanAmount, String loanTerm, String purpose, String employmentStatus,
			String income) {
		super();
		this.Application_id = Application_id;
		this.fullName = fullName;
		this.accountNumber = accountNumber;
		this.email = email;
		this.phone = phone;
		this.loanType = loanType;
		this.loanAmount = loanAmount;
		this.loanTerm = loanTerm;
		this.purpose = purpose;
		this.employmentStatus = employmentStatus;
		this.income = income;
	}


	public int getApplication_id() {
		return Application_id;
	}


	public void setApplication_id(int application_id) {
		this.Application_id = application_id;
	}


	public String getFullName() {
		return fullName;
	}


	public void setFullName(String fullName) {
		this.fullName = fullName;
	}


	public String getAccountNumber() {
		return accountNumber;
	}


	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}


	public String getEmail() {
		return email;
	}


	public void setEmail(String email) {
		this.email = email;
	}


	public String getPhone() {
		return phone;
	}


	public void setPhone(String phone) {
		this.phone = phone;
	}


	public String getLoanType() {
		return loanType;
	}


	public void setLoanType(String loanType) {
		this.loanType = loanType;
	}


	public String getLoanAmount() {
		return loanAmount;
	}


	public void setLoanAmount(String loanAmount) {
		this.loanAmount = loanAmount;
	}


	public String getLoanTerm() {
		return loanTerm;
	}


	public void setLoanTerm(String loanTerm) {
		this.loanTerm = loanTerm;
	}


	public String getPurpose() {
		return purpose;
	}


	public void setPurpose(String purpose) {
		this.purpose = purpose;
	}


	public String getEmploymentStatus() {
		return employmentStatus;
	}


	public void setEmploymentStatus(String employmentStatus) {
		this.employmentStatus = employmentStatus;
	}


	public String getIncome() {
		return income;
	}


	public void setIncome(String income) {
		this.income = income;
	}
	

}
