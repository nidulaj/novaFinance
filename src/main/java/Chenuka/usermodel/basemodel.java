package Chenuka.usermodel;

public abstract class basemodel {
	 protected   int id;
//getter,setter
	public basemodel(int id) {
		super();
		this.id = id;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}
	//method
	public abstract boolean validatePassword(String inputPassword);
}
