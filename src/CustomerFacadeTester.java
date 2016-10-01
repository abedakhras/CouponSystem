import java.text.ParseException;
import java.text.SimpleDateFormat;

import dbdao.CouponDBDAO;
import facade.CompanyFacade;
import facade.CouponClientFacade;
import facade.CustomerFacade;
import Beans.Coupon;
import Beans.Customer;
import CouponSystem.CouponSystem;
import CouponsExceptipn.CouponSystemException;
import Enums.ClientType;
import Enums.CouponType;
/*
 * ABED ELBASSET ABED ELQADER 
 * TEL: 0507273222
 */

public class CustomerFacadeTester {

	public static void main(String[] args) {
		try {
		// TODO Auto-generated method stub
		CouponClientFacade companyClinet=CouponSystem.getInstace().login("Aroma Espresso Bar","Aroma123454" , ClientType.customer);
		CompanyFacade companyhandler = (CompanyFacade)companyClinet;
		
			
			
			
			
			
			
			
		System.out.println("###########################");
		System.out.println("WELCOME TO CUSOMER FACADE");
		CouponClientFacade USER = CouponSystem.getInstace().login("aldar", "aldar123454", ClientType.customer);
		System.out.println("#################");
		System.out.println("LOGIN METHOD WHITH USER=Aroma1 Espresso Bar AND PASS=Aroma123454:");
		System.out.println("expected result client type =  CustomerFacade []      :"+ "     result   " + USER.toString());
		System.out.println("YOU ARE LOGGEND IN");
		System.out.println("\n");
		
		
		CustomerFacade userLogged = (CustomerFacade)USER;//CASR FROM CouponClientFacade TO CustomerFacade
		/*
		 * INITIALIZE COUPON EXITE 
		 */
				java.util.Date startDate;
				SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
				startDate = formatter.parse( "16/09/2016");
				java.util.Date endDate = formatter.parse("25/12/2016");
				int aMOUNT = 450;
				CouponType tYPE= CouponType.CLEAN;
				String mESSAGE ="60 % the products coast";
				double pRICE = 300.00;
				String iMAGE="d:// images / asdasdas";
				Coupon coupon =new Coupon("Aroma COUPON 1", startDate, endDate, aMOUNT, tYPE, mESSAGE, pRICE, iMAGE);
				coupon.setID(416);
		/*
		 *  purchase Coupon ADD TO JION TABLE
		 */
		//	System.out.println("purchase Coupon");
		//	userLogged.purchaseCoupon(companyhandler.getCoupon(419));
		//	System.out.println("the coupon has been purchased");
		
		/*
		 * getAll purchase coupons
		 */
		//		System.out.println("the Purchased COUPONS: ");
		//		System.out.println(userLogged.getAllPurshaseCoupons());
		
		
		/*
		 * GET COUPONS BY TYPE
		 */
		//		
		//		System.out.println("GET COUPONS BY TYPE");
		//		System.out.println(userLogged.getAllPurshaseCouponsByType(coupon));
		
		/*
		 * GET COUPONS BY PRICE
		 */
		
			//				System.out.println("GET COUPONS BY PRICE");
			//				System.out.println(userLogged.getAllPurshaseCouponsByPrice(300.00));
		
		
		
		
		
		} catch (CouponSystemException | ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
