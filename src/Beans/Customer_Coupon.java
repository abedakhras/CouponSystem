package Beans;
/*
 * ABED ELBASSET ABED ELQADER 
 * TEL: 0507273222
 */
public class Customer_Coupon {
	private long CUST_ID;
	private long COUPON_ID;
	
	public Customer_Coupon(long CUST_ID,long COUPON_ID){
		this.CUST_ID = CUST_ID;
		this.COUPON_ID=COUPON_ID;
	}
	
	
	public long getCUST_ID() {
		return CUST_ID;
	}
	public void setCUST_ID(long cUST_ID) {
		CUST_ID = cUST_ID;
	}
	public long getCOUPON_ID() {
		return COUPON_ID;
	}
	public void setCOUPON_ID(long cOUPON_ID) {
		COUPON_ID = cOUPON_ID;
	}
	
}
