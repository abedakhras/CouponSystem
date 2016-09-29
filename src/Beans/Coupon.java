package Beans;

/*
 * ABED ELBASSET ABED ELQADER 
 * TEL: 0507273222
 */
import java.util.Calendar;
import java.util.Date;

public class Coupon {
	private long ID;
	private String TITLE;
	private Date START_DATE;
	private Date END_DATE;
	private Integer AMOUNT;
	private Enums.CouponType TYPE;
	private String MESSAGE;
	private Double PRICE;
	private String IMAGE;

	public Coupon(String tITLE, java.util.Date startDate, java.util.Date endDate, Integer aMOUNT, Enums.CouponType tYPE, String mESSAGE,
			Double pRICE, String iMAGE) {
		super();
		TITLE = tITLE;
		START_DATE = startDate;
		END_DATE = endDate;
		AMOUNT = aMOUNT;
		TYPE = tYPE;
		MESSAGE = mESSAGE;
		PRICE = pRICE;
		IMAGE = iMAGE;
	}


	public long getID() {
		return ID;
	}

	public void setID(long iD) {
		ID = iD;
	}

	public String getTITLE() {
		return TITLE;
	}

	public void setTITLE(String tITLE) {
		TITLE = tITLE;
	}

	public Date getSTART_DATE() {
		return START_DATE;
	}

	public void setSTART_DATE(Date sTART_DATE) {
		START_DATE = sTART_DATE;
	}

	public Date getEND_DATE() {
		return END_DATE;
	}

	public void setEND_DATE(Date eND_DATE) {
		END_DATE = eND_DATE;
	}

	public Integer getAMOUNT() {
		return AMOUNT;
	}

	public void setAMOUNT(Integer aMOUNT) {
		AMOUNT = aMOUNT;
	}

	public Enums.CouponType getTYPE() {
		return TYPE;
	}

	public void setTYPE(Enums.CouponType tYPE) {
		TYPE = tYPE;
	}

	public String getMESSAGE() {
		return MESSAGE;
	}

	public void setMESSAGE(String mESSAGE) {
		MESSAGE = mESSAGE;
	}

	public Double getPRICE() {
		return PRICE;
	}

	public void setPRICE(Double pRICE) {
		PRICE = pRICE;
	}

	public String getIMAGE() {
		return IMAGE;
	}

	public void setIMAGE(String iMAGE) {
		IMAGE = iMAGE;
	}
	@Override
	public String toString() {
		return "Coupon [ID=" + ID + ", TITLE=" + TITLE + ", START_DATE=" + START_DATE + ", END_DATE=" + END_DATE
				+ ", AMOUNT=" + AMOUNT + ", TYPE=" + TYPE + ", MESSAGE=" + MESSAGE + ", PRICE=" + PRICE + ", IMAGE="
				+ IMAGE + "]\n";
	}


	public boolean ExpiredCoupon(){
		Date theCurrDate=Calendar.getInstance().getTime();
		if(this.END_DATE.after(theCurrDate)){
			return true;
		}
		return false; 
	}
}
