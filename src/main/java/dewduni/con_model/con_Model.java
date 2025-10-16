package dewduni.con_model;

public class con_Model {
    private int inquiryId;
    private String fullName;
    private String email;
    private String phoneNumber;
    private String accountNumber;
    private String subject;
    private String message;
    private String submittedAt;

    // Parameterized Constructor
    public con_Model(int inquiryId, String fullName, String email, String phoneNumber,
                     String accountNumber, String subject, String message, String submittedAt) {
        this.inquiryId = inquiryId;
        this.fullName = fullName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.accountNumber = accountNumber;
        this.subject = subject;
        this.message = message;
        this.submittedAt = submittedAt;
    }

    // Default Constructor
    public con_Model() {}

    // Getters and Setters
    public int getInquiryId() {
        return inquiryId;
    }

    public void setInquiryId(int inquiryId) {
        this.inquiryId = inquiryId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getSubmittedAt() {
        return submittedAt;
    }

    public void setSubmittedAt(String submittedAt) {
        this.submittedAt = submittedAt;
    }
}
