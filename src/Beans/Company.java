package Beans;
/*
 * ABED ELBASSET ABED ELQADER 
 * TEL: 0507273222
 */
public class Company {
	private long ID;
	private String COMP_NAME;
	private String PASSWORD;
	private String EMAIL;

	public Company(String comp_Name, String passWord, String email) {
		super();
		COMP_NAME = comp_Name;
		PASSWORD = passWord;
		EMAIL = email;
	}
	
	

	public long getID() {
		return ID;
	}

	public void setID(long iD) {
		ID = iD;
	}

	public String getComp_Name() {
		return COMP_NAME;
	}

	public void setComp_Name(String comp_Name) {
		COMP_NAME = comp_Name;
	}

	public String getPassWord() {
		return PASSWORD;
	}

	public void setPassWord(String passWord) {
		PASSWORD = passWord;
	}

	public String getEmail() {
		return EMAIL;
	}

	public void setEmail(String email) {
		EMAIL = email;
	}

	@Override
	public String toString() {
		return "Company ID=" + ID + ", COMP_NAME=" + COMP_NAME + ", PASSWORD=" + PASSWORD + ", EMAIL=" + EMAIL + "\n";
	}
	

}
