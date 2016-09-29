package Beans;
/*
 * ABED ELBASSET ABED ELQADER 
 * TEL: 0507273222
 */
public class Customer {
	private long ID;
	private String CUST_NAME;
	private String PASSWORD;
	
	public Customer(String cUST_NAME, String pASSWORD) {
		super();
		CUST_NAME = cUST_NAME;
		PASSWORD = pASSWORD;
	}

	public long getID() {
		return ID;
	}

	public void setID(long iD) {
		ID = iD;
	}

	public String getCUST_NAME() {
		return CUST_NAME;
	}

	public void setCUST_NAME(String cUST_NAME) {
		CUST_NAME = cUST_NAME;
	}

	public String getPASSWORD() {
		return PASSWORD;
	}

	public void setPASSWORD(String pASSWORD) {
		PASSWORD = pASSWORD;
	}

	@Override
	public String toString() {
		return "Customer [ID=" + ID + ", CUST_NAME=" + CUST_NAME + ", PASSWORD=" + PASSWORD + "\n";
	}
	
	
	
}
