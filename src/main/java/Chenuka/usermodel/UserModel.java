package Chenuka.usermodel;

public class UserModel extends basemodel implements Verifiable {
   //attributes
    private String name;
    private String email;
    private String password;
    private String phone;
    private String securityQuestion;
    private String securityAnswer;
    //constructor
	public UserModel(int id, String name, String email, String password, String phone, String securityQuestion,
			String securityAnswer) {
		super(id);
		this.name = name;
		this.email = email;
		this.password = password;
		this.phone = phone;
		this.securityQuestion = securityQuestion;
		this.securityAnswer = securityAnswer;
		
	}
//getter,setter
	public String getName() {
		return name;
	}

	public String getEmail() {
		return email;
	}

	public String getPassword() {
		return password;
	}

	public String getPhone() {
		return phone;
	}

	public String getSecurityQuestion() {
		return securityQuestion;
	}

	public String getSecurityAnswer() {
		return securityAnswer;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public void setSecurityQuestion(String securityQuestion) {
		this.securityQuestion = securityQuestion;
	}

	public void setSecurityAnswer(String securityAnswer) {
		this.securityAnswer = securityAnswer;
	}//methods
	
	// Implement interface method
	    @Override
	    public boolean verifySecurityAnswer(String inputAnswer) {
	        return this.securityAnswer.equalsIgnoreCase(inputAnswer);
	    }
	 // Implement abstract method from basemodel   
	    @Override
	    public boolean validatePassword(String inputPassword) {
	        if (this.password == null || inputPassword == null) {
	            return false;
	        }
	        return this.password.equalsIgnoreCase(inputPassword);
	    }
	    
	}


    