import java.sql.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;

import dbdao.CompanyDBDAO;
import dbdao.CouponDBDAO;
import facade.AdminFacade;
import facade.CompanyFacade;
import facade.CouponClientFacade;
import Beans.Coupon;
import CouponSystem.CouponSystem;
import CouponsExceptipn.CouponSystemException;
import Enums.ClientType;
import Enums.CouponType;
/*
 * ABED ELBASSET ABED ELQADER 
 * TEL: 0507273222
 */

public class CompanyFacadeTester {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("           WELCOME TO COMPANY FACADE TESTER");
		System.out.println("###########################################################");
		try {
			CouponClientFacade companyClinet=CouponSystem.getInstace().login("Aroma Espresso Bar","Aroma123454" , ClientType.company);
			System.out.println("#################");
			System.out.println("LOGIN METHOD WHITH USER=Aroma1 Espresso Bar AND PASS=Aroma123454:");
			System.out.println("expected result client type =  CompanyFacade []      :"+ "     result   " + companyClinet.toString());
			System.out.println("YOU ARE LOGGEND IN");
			System.out.println("\n");
			/*
			 * CATS THE COMPANYCLIENT FROM COUPONCLIENTFACADE TO COMPANYFACADE
			 */
			CompanyFacade companyhandler = (CompanyFacade)companyClinet;
			CouponDBDAO temp = new CouponDBDAO();// handler
			java.util.Date startDate;
			SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
			startDate = formatter.parse( "09/09/2014");
			java.util.Date endDate = formatter.parse("05/12/2015");
			int aMOUNT = 311;
			CouponType tYPE= CouponType.FRUITS;
			String mESSAGE ="20 % the products coast";
			double pRICE = 23.00;
			String iMAGE="d:// images / asdasdas";
			Coupon coupon =new Coupon("Aroma COUPON 7 ", startDate, endDate, aMOUNT, tYPE, mESSAGE, pRICE, iMAGE);
			
			/*
			 * CREATE THE COUPON AND JION IT TO THE LOGGNED COMPANY
			 */
			
			//				System.out.println("CREATE COUPON :");
			//				companyhandler.createCoupon(coupon);
			//				System.out.println("THE COUPON HAS BEEN ADDED");
			
			/*
			 * REMOVE THE COUPON FORM THE COUPON TABLE AND FROM THE JION TABLE
			 */
		
			//	System.out.println("REMOVE THE COUPON ");
			//	coupon.setID(415);
			//	companyhandler.removeCoupon(coupon);
			//	System.out.println("THE COUPON HAS BEEN DELETED .");
		
			/*
			 *  UPDATE THE COUPON DETAILS
			 */
			
			//	System.out.println("UPDATE  COUPON DETAILS ");
			//	coupon.setID(416);
			//	companyhandler.updateCoupon(coupon);
			//	System.out.println("THE COUPON HAS BEEN UPDATED .");
			
			/*
			 * GET THE COUPON BY ID 
			 */
			//	System.out.println("GET THE COUPON BY ID :");
			//	System.out.println(companyhandler.getCoupon(416));
			//	System.out.println("THE COUPON HAS BEEN GOTTEN");
			
			/*
			 * GET ALL COUPONS 
			 */
			//	System.out.println("COUPONS LIST :");
			//	System.out.println(companyhandler.getAllCoupon());
			
			/*
			 * GET COUPONS BY TYPE
			 */
			//	System.out.println("GET COUPONS BY TYPE :");
			//	System.out.println(companyhandler.getCouponByType(coupon));
			
			
			
		} catch (CouponSystemException  |  ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
