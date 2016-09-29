package facade;

import java.util.Collection;

import dbdao.CouponDBDAO;
import dbdao.CustomerDBDAO;
import dbdao.Customer_CouponDBDAO;
import Beans.Coupon;
import Beans.Customer;
import CouponsExceptipn.CouponSystemException;
import Enums.ClientType;
/*
 * WRITTEN BY ABED ELBASSET ABED ELQADER 
 * TEL: 0507273222
 */
public class CustomerFacade implements CouponClientFacade {
	private Customer CustomerLoggedIn;
	public CustomerFacade() {
		// TODO Auto-generated constructor stub
	}
	public void purchaseCoupon(Coupon Coupon) throws CouponSystemException {
		CouponDBDAO  CouponDBDAO=new CouponDBDAO();
		Customer_CouponDBDAO Customer_CouponDBDAO = new Customer_CouponDBDAO();
		try {
			Coupon.setAMOUNT((Coupon.getAMOUNT()-1));
			
			CouponDBDAO.updateCoupon(Coupon);
			Customer_CouponDBDAO.PurchaseCoupon(Coupon ,CustomerLoggedIn );
			
		} catch (CouponSystemException e) {
			throw new CouponSystemException("purchase Coupon ERROR :CustomerFacade.CLASS ",e);
		}
	}
	public Collection<Coupon>  getAllPurshaseCoupons() throws CouponSystemException{
		Collection <Coupon> CouponList =null;
		Customer_CouponDBDAO Customer_CouponDBDAO= new Customer_CouponDBDAO();
		try {
			CouponList=Customer_CouponDBDAO.getAllPurchasedCoupons(CustomerLoggedIn);
		} catch (CouponSystemException e) {
			// TODO Auto-generated catch block
			throw new CouponSystemException("getAllPurshaseCoupons ERROR :CustomerFacade.CLASS ",e);

		}
		return CouponList;
	}
	public Collection<Coupon>  getAllPurshaseCouponsByType(Coupon Coupon) throws CouponSystemException{
		Customer_CouponDBDAO Customer_CouponDBDAO= new Customer_CouponDBDAO();
		Collection <Coupon> CouponList =null;
		try {
			CouponList=Customer_CouponDBDAO.getAllPurchasedCouponsByType(CustomerLoggedIn,Coupon);
		} catch (CouponSystemException e) {
			// TODO Auto-generated catch block
			throw new CouponSystemException("getAllPurshaseCouponsByType ERROR :CustomerFacade.CLASS ",e);
		}
		return CouponList;
	}
	public Collection<Coupon>  getAllPurshaseCouponsByPrice(double price) throws CouponSystemException{
		Collection <Coupon> CouponList =null;
		Customer_CouponDBDAO Customer_CouponDBDAO= new Customer_CouponDBDAO();
		try {
			CouponList=Customer_CouponDBDAO.getAllPurchasedCouponsByPrice(CustomerLoggedIn,price);
		} catch (CouponSystemException e) {
			// TODO Auto-generated catch block
			throw new CouponSystemException("getAllPurshaseCouponsByPrice ERROR :CustomerFacade.CLASS ",e);
		}
		return CouponList;
	}
	
	@Override
	public CouponClientFacade Login(String name, String password, ClientType type) {
		CustomerDBDAO CustomerDBDAO= new CustomerDBDAO();
		try {
			if(CustomerDBDAO.login(name, password)){
				this.CustomerLoggedIn=CustomerDBDAO.getCustomer(name);
				return this;
			}else{
				return null;
			}
		} catch (CouponSystemException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
	}
	
	@Override
	public String toString() {
		return "CustomerFacade []";
	}
	
}
