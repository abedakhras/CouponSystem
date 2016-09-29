package daoInterfaces;
/*
 * WRITTEN BY ABED ELBASSET ABED ELQADER 
 * TEL: 0507273222
 */
import java.util.Collection;

import Beans.Company;
import Beans.Coupon;
import CouponsExceptipn.CouponSystemException;

public interface Company_Coupon {
	 void CreateCoupon(Company company , Coupon coupon ) throws CouponSystemException;
	 void removeCoupon(Coupon coupon) throws CouponSystemException;
     Collection<Coupon> getAllCoupons(Company company) throws CouponSystemException;
     Collection<Coupon> getAllCouponsByType(Company company,Coupon coupon) throws CouponSystemException;
	 
}
