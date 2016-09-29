package Beans;
/*
 * ABED ELBASSET ABED ELQADER 
 * TEL: 0507273222
 */
public class Company_Coupon {
	private long COMP_ID;
	private long COUPON_ID;
	
	
	public Company_Coupon(long cOMP_ID, long cOUPON_ID) {
		super();
		COMP_ID = cOMP_ID;
		COUPON_ID = cOUPON_ID;
	}


	public long getCOMP_ID() {
		return COMP_ID;
	}


	public void setCOMP_ID(long cOMP_ID) {
		COMP_ID = cOMP_ID;
	}


	public long getCOUPON_ID() {
		return COUPON_ID;
	}


	public void setCOUPON_ID(long cOUPON_ID) {
		COUPON_ID = cOUPON_ID;
	}
	
	
}
